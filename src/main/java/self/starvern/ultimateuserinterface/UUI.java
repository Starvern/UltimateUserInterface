package self.starvern.ultimateuserinterface;

import org.bukkit.Bukkit;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.ServicePriority;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.events.GuiListener;
import self.starvern.ultimateuserinterface.gui.region.StaticGuiRegion;
import self.starvern.ultimateuserinterface.item.field.impl.ComponentField;
import self.starvern.ultimateuserinterface.item.field.impl.MaterialField;
import self.starvern.ultimateuserinterface.item.property.impl.CustomNameProperty;
import self.starvern.ultimateuserinterface.item.property.impl.MaterialProperty;
import self.starvern.ultimateuserinterface.macro.impl.PlayerMessageMacro;
import self.starvern.ultimateuserinterface.macro.impl.SetMaterialMacro;
import self.starvern.ultimateuserinterface.macro.impl.StaticMacro;
import self.starvern.ultimateuserinterface.managers.ContextManager;
import self.starvern.ultimateuserinterface.managers.GuiManager;
import self.starvern.ultimateuserinterface.registry.FieldRegistry;
import self.starvern.ultimateuserinterface.registry.MacroRegistry;
import self.starvern.ultimateuserinterface.registry.RegionRegistry;

import java.io.File;
import java.util.logging.Logger;

public class UUI
{
    private static final String API_NAME = "UUI";

    private final UUIPlugin plugin;
    private final Logger logger;

    private final FieldRegistry fieldRegistry;
    private final RegionRegistry regionRegistry;
    private final MacroRegistry macroRegistry;

    private final GuiManager guiManager;
    private final ContextManager contextManager;

    protected UUI(UUIPlugin plugin)
    {
        this.plugin = plugin;
        this.logger = Logger.getLogger(API_NAME);
        this.fieldRegistry = new FieldRegistry(this);
        this.regionRegistry = new RegionRegistry(this);
        this.macroRegistry = new MacroRegistry(this);

        this.guiManager = new GuiManager(
                this.fieldRegistry,
                this.regionRegistry,
                this.macroRegistry,
                new File(this.plugin.getDataFolder(), "gui")
        );

        this.contextManager = new ContextManager();
    }

    /**
     * Registers this API with the {@link org.bukkit.plugin.ServicesManager}.
     * @since 0.8.0
     */
    public void register()
    {
        Bukkit.getServicesManager().register(
                UUI.class,
                this,
                this.plugin,
                ServicePriority.Normal
        );
    }

    /**
     * Used for persistent data containers, or other means where a key is necessary.
     * Note: Should only be used by UUI, any other plugins should construct their own.
     * @return The {@link NamespacedKey} associated with this API.
     * @since 0.8.0
     */
    public NamespacedKey getInternalKey(String value)
    {
        return new NamespacedKey(this.plugin, value);
    }

    /**
     * @param namespacedString The {@link String} representation of a {@link NamespacedKey}.
     * @return The {@link NamespacedKey}, or null if its invalid.
     * @since 0.8.0
     */
    public @Nullable NamespacedKey rebuildKey(String namespacedString)
    {
        if (!namespacedString.contains(":"))
            return this.getInternalKey(namespacedString);

        NamespacedKey key = NamespacedKey.fromString(namespacedString);
        if (key == null)
            this.logger.warning("Invalid namespaced key string: " + namespacedString);

        return key;
    }

    /**
     * @return The instance of {@link org.bukkit.plugin.java.JavaPlugin} for this API.
     * @since 0.8.0
     */
    public UUIPlugin getPlugin()
    {
        return this.plugin;
    }

    /**
     * Used by the API's different components for logging.
     * @return The {@link Logger} for this API.
     * @since 0.8.0
     */
    public Logger getLogger()
    {
        return this.logger;
    }

    /**
     * Loads all data from the disk and re-initializes the API.
     * @since 0.8.0
     */
    public void reload()
    {
        this.fieldRegistry.register(
                this.getInternalKey("material"),
                MaterialField::new,
                MaterialProperty::new,
                ContextPriority.HIGHEST
        );

        this.fieldRegistry.register(
                this.getInternalKey("name"),
                ComponentField::new,
                CustomNameProperty::new,
                ContextPriority.NORMAL
        );

        this.macroRegistry.register(new PlayerMessageMacro(this));
        this.macroRegistry.register(new StaticMacro(this));
        this.macroRegistry.register(new SetMaterialMacro(this));

        this.regionRegistry.register(this.getInternalKey("static"), StaticGuiRegion::new);
        this.guiManager.loadGuis();
    }

    public FieldRegistry getFieldRegistry()
    {
        return this.fieldRegistry;
    }

    public RegionRegistry getRegionRegistry()
    {
        return regionRegistry;
    }

    public GuiManager getGuiManager()
    {
        return this.guiManager;
    }

    public ContextManager getContextManager()
    {
        return this.contextManager;
    }

    public MacroRegistry getMacroRegistry()
    {
        return this.macroRegistry;
    }
}
