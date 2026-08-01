package self.starvern.ultimateuserinterface;

import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;
import self.starvern.ultimateuserinterface.commands.InterfaceCommand;
import self.starvern.ultimateuserinterface.events.*;

import java.io.File;
import java.util.List;

public class UUIPlugin extends JavaPlugin
{
    private UUI api;

    @Override
    public void onEnable()
    {
        this.api = new UUI(this);
        this.api.register();

        this.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS,
                commands ->
            commands.registrar().register(
                    InterfaceCommand.createCommand(this.api).build(),
                    "Manage guis",
                    List.of("if")
            )
        );

        Bukkit.getPluginManager().registerEvents(new GuiListener(), this);
        Bukkit.getPluginManager().registerEvents(new InventoryClickListener(this.api), this);
        Bukkit.getPluginManager().registerEvents(new InventoryCloseListener(this.api), this);
        Bukkit.getPluginManager().registerEvents(new InventoryDragListener(this.api), this);
        Bukkit.getPluginManager().registerEvents(new InventoryOpenListener(this.api), this);

        load();
    }

    @Override
    public void onDisable()
    {
        api = null;
    }

    /**
     * @return The instance of UUI API.
     * @since 0.5.0
     */
    public UUI getApi()
    {
        return api;
    }

    /**
     * Creates any required files and loads all Guis
     * @since 0.5.0
     */
    public void load()
    {
        File folder = new File(getDataFolder(), "gui");
        boolean created = folder.mkdirs();
        if (created)
        {
            this.getLogger().info("Created gui folder. [UltimateUserInterface/gui]");
            this.saveResource("gui/example_menu.yml", false);
        }

        this.api.reload();
    }
}
