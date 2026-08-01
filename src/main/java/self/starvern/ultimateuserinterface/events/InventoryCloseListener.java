package self.starvern.ultimateuserinterface.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.api.GuiCloseEvent;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiPage;

public class InventoryCloseListener implements Listener
{
    private final UUI api;

    public InventoryCloseListener(UUI api)
    {
        this.api = api;
    }

    @EventHandler
    public void onInventoryCloseEvent(InventoryCloseEvent event)
    {
        Inventory inventory = event.getInventory();

        if (!(event.getPlayer() instanceof Player player))
            return;

        if (!(inventory.getHolder() instanceof GuiPage))
            return;

        @Nullable GuiContext context = this.api.getContextManager().getContext(player);

        if (context == null)
        {
            this.api.getLogger().warning("Player inside GUI without context.");
            player.closeInventory();
            return;
        }

        GuiCloseEvent guiCloseEvent = new GuiCloseEvent(context);
        Bukkit.getPluginManager().callEvent(guiCloseEvent);
    }
}
