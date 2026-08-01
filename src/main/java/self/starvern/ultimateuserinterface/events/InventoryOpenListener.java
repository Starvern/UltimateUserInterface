package self.starvern.ultimateuserinterface.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryOpenEvent;
import org.bukkit.inventory.Inventory;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.api.GuiOpenEvent;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiPage;

public class InventoryOpenListener implements Listener
{
    private final UUI api;

    public InventoryOpenListener(UUI api)
    {
        this.api = api;
    }

    @EventHandler
    public void onInventoryOpenEvent(InventoryOpenEvent event)
    {
        Inventory inventory = event.getInventory();

        if (!(event.getPlayer() instanceof Player player))
            return;

        if (!(inventory.getHolder() instanceof GuiPage page))
            return;

        @Nullable GuiContext context = this.api.getContextManager().getContext(player);

        if (context == null)
        {
            this.api.getLogger().warning("Player inside GUI without context.");
            player.closeInventory();
            return;
        }

        GuiOpenEvent guiOpenEvent = new GuiOpenEvent(context);
        Bukkit.getPluginManager().callEvent(guiOpenEvent);
        event.setCancelled(guiOpenEvent.isCancelled());
    }
}
