package self.starvern.ultimateuserinterface.gui;

import com.google.common.collect.ImmutableMap;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.api.GuiEvent;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.region.GuiRegion;
import self.starvern.ultimateuserinterface.parser.ComponentParser;

import java.util.HashMap;
import java.util.Map;

public class GuiPage implements InventoryHolder
{
    private final int rows;
    private final Map<Integer, GuiItem> currentItems = new HashMap<>();
    private final Map<String, GuiRegion> regions;
    private Inventory inventory;

    public GuiPage(
            int rows,
            Map<String, GuiRegion> regions
    ) {
        this.rows = rows;
        this.regions = regions;
    }

    @Override
    public @NotNull Inventory getInventory() throws IllegalStateException
    {
        if (this.inventory == null)
            throw new IllegalStateException("GuiPage has not been rendered yet.");
        return this.inventory;
    }

    /**
     * @return An immutable copy of every region within this page.
     * @since 0.8.0
     */
    public Map<String, GuiRegion> getRegions()
    {
        return ImmutableMap.copyOf(this.regions);
    }

    public @Nullable GuiItem getItemAt(int slot)
    {
        return this.currentItems.get(slot);
    }

    public void vacate(int slot)
    {
        this.currentItems.remove(slot);
    }

    /**
     * Renders this page's owned {@link Inventory} from the config.
     * @param context The {@link GuiContext} to render in.
     * @since 0.8.0
     */
    public void render(GuiContext context)
    {
        Component title = ComponentParser.parse(context.getOpenGui().getTitle());

        if (this.inventory == null)
            this.inventory = Bukkit.createInventory(
                    this,
                    9*this.rows,
                    title
            );

        this.currentItems.clear();
        for (GuiRegion region : this.regions.values())
            this.currentItems.putAll(region.render(context));

        this.refresh(context);
    }

    /**
     * Refreshes the {@link Inventory} with the current state.
     * @param context The {@link GuiContext} to refresh in.
     * @since 0.8.0
     */
    public void refresh(GuiContext context)
    {
        if (this.inventory == null)
        {
            context.getLogger().warning("Attempted to refresh a null inventory.");
            return;
        }

        for (Map.Entry<Integer, GuiItem> entry : this.currentItems.entrySet())
        {
            int slot = entry.getKey();
            this.inventory.setItem(slot, entry.getValue().render(context));
        }
    }

    public void executeActions(GuiEvent event)
    {
        for (GuiItem item : this.currentItems.values())
            item.executeActions(event);
    }
}
