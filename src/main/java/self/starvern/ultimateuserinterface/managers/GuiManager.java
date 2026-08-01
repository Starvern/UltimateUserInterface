package self.starvern.ultimateuserinterface.managers;

import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.Gui;
import self.starvern.ultimateuserinterface.gui.GuiPage;
import self.starvern.ultimateuserinterface.gui.region.GuiRegion;
import self.starvern.ultimateuserinterface.item.ItemTemplate;
import self.starvern.ultimateuserinterface.registry.FieldRegistry;
import self.starvern.ultimateuserinterface.registry.MacroRegistry;
import self.starvern.ultimateuserinterface.registry.RegionRegistry;

import java.io.File;
import java.util.*;
import java.util.logging.Logger;

public class GuiManager
{
    private final Logger logger = Logger.getLogger("UUI:GuiManager");
    private final Map<String, FileConfiguration> cachedConfigs = new HashMap<>();

    private final FieldRegistry fieldRegistry;
    private final RegionRegistry regionRegistry;
    private final MacroRegistry macroRegistry;

    private final File guiFolder;

    public GuiManager(
            FieldRegistry fieldRegistry,
            RegionRegistry regionRegistry,
            MacroRegistry macroRegistry,
            File guiFolder)
    {
        this.fieldRegistry = fieldRegistry;
        this.regionRegistry = regionRegistry;
        this.macroRegistry = macroRegistry;
        this.guiFolder = guiFolder;
    }

    /**
     * Builds {@link GuiContext} and opens an {@link org.bukkit.inventory.Inventory} for the player.
     * @param gui The {@link Gui} to open.
     * @param player The {@link Player} to show it to.
     * @return The newly created {@link GuiContext}.
     * @since 0.8.0
     */
    public @Nullable GuiContext openGui(Gui gui, Player player)
    {
        GuiPage firstPage = gui.getPage(0);
        GuiContext context = new GuiContext(gui, firstPage, player);

        for (GuiPage page : gui.getPages())
            page.render(context);

        context.open(player);

        return context;
    }

    public void loadGuis()
    {
        this.cachedConfigs.clear();

        @Nullable File[] files = guiFolder.listFiles();
        if (files == null)
        {
            this.logger.warning("No files inside gui folder.");
            return;
        }

        for (@Nullable File file : files)
        {
            if (file == null)
                continue;

            YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
            String guiId = file.getName().replace(".yml", "");

            this.cachedConfigs.put(guiId, config);
        }
    }

    public @Nullable Gui instantiateGui(String id)
    {
        @Nullable FileConfiguration config = cachedConfigs.get(id);
        if (config == null)
            return null;

        Gui gui = guiFrom(id, config);
        if (gui == null)
        {
            this.logger.warning("Unknown/invalid gui file: " + id);
            return null;
        }

        return gui;
    }

    private @Nullable Gui guiFrom(String id, FileConfiguration config)
    {
        String title = config.getString("title", "");
        @Nullable String permission = config.getString("permission", null);
        int refreshRateTicks = config.getInt(
                "tick",
                config.getInt("refreshRateTick", -1)
        );

        @Nullable List<GuiPage> pages = buildPages(config);

        if (pages == null)
            return null;

        return new Gui(id, title, permission, pages, refreshRateTicks);
    }

    private List<GuiPage> buildPages(FileConfiguration config)
    {
        if (!config.isList("patterns"))
            return null;

        List<GuiPage> pages = new ArrayList<>();

        for (String patternName : config.getStringList("patterns"))
        {
            if (!config.isList(patternName))
                continue;

            List<String> pattern = config.getStringList(patternName);

            Map<String, GuiRegion> regions = buildRegions(pattern, config);
            pages.add(new GuiPage(pattern.size(), regions));
        }

        return pages;
    }

    private Map<String, GuiRegion> buildRegions(List<String> pattern, FileConfiguration config)
    {
        Map<String, List<Integer>> rawRegions = new HashMap<>();
        for (int row = 0; row < pattern.size(); row++)
        {
            String patternRow = pattern.get(row);
            for (int col = 0; col < patternRow.length(); col++)
            {
                String itemId = String.valueOf(patternRow.charAt(col));

                int slot = 9*row + col;

                rawRegions.computeIfAbsent(itemId, k -> new ArrayList<>())
                        .add(slot);
            }
        }

        Map<String, GuiRegion> regions = new HashMap<>();

        for (String itemId : rawRegions.keySet())
        {
            @Nullable ConfigurationSection section = config.getConfigurationSection(itemId);
            if (!config.isConfigurationSection(itemId) || section == null)
                continue;

            String namespacedRegionType = section.getString("region_type", "static");

            @Nullable GuiRegion region = this.regionRegistry.build(
                    namespacedRegionType,
                    itemId,
                    new ItemTemplate(fieldRegistry, macroRegistry, section),
                    rawRegions.get(itemId)
            );

            if (region != null)
                regions.put(itemId, region);
        }

        return regions;
    }
}
