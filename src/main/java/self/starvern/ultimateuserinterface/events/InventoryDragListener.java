package self.starvern.ultimateuserinterface.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.*;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.api.GuiClickEvent;
import self.starvern.ultimateuserinterface.api.GuiClickType;
import self.starvern.ultimateuserinterface.api.GuiDragEvent;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiItem;
import self.starvern.ultimateuserinterface.gui.GuiPage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class InventoryDragListener implements Listener
{
    private final UUI api;

    public InventoryDragListener(UUI api)
    {
        this.api = api;
    }

    @EventHandler
    public void onInventoryDragEvent(InventoryDragEvent event)
    {
        Inventory inventory = event.getInventory();

        if (!(event.getWhoClicked() instanceof Player player))
            return;

        if (!(inventory.getHolder() instanceof GuiPage page))
            return;

        @Nullable GuiContext context = this.api.getContextManager().getContext(player);

        if (context == null)
        {
            event.setCancelled(true);
            this.api.getLogger().warning("Player inside GUI without context.");
            player.closeInventory();
            return;
        }

        InventoryView view = event.getView();

        boolean insidePage = false;

        for (int slot : event.getRawSlots())
        {
            Inventory rawInventory = view.getInventory(slot);

            if (rawInventory != null && rawInventory.getHolder() instanceof GuiPage)
                insidePage = true;
        }

        // same as click event.
        if (event.getRawSlots().size() <= 1)
        {
            int slot = event.getRawSlots().toArray(new Integer[0])[0];

            @Nullable GuiItem guiItem = page.getItemAt(slot);

            GuiClickEvent guiClickEvent = new GuiClickEvent(
                    context,
                    (event.getType().equals(DragType.EVEN)) ? ClickType.LEFT : ClickType.RIGHT,
                    guiItem,
                    page.getInventory().getItem(slot),
                    event.getCursor(),
                    (event.getType().equals(DragType.EVEN)) ? InventoryAction.PLACE_SOME : InventoryAction.PLACE_ONE,
                    GuiClickType.PUT,
                    slot,
                    insidePage,
                    false
            );

            Bukkit.getPluginManager().callEvent(guiClickEvent);
            event.setCancelled(guiClickEvent.isCancelled());
            return;
        }

        List<GuiItem> items = new ArrayList<>();
        Map<Integer, ItemStack> newItems = event.getNewItems();

        for (int slot : event.getRawSlots())
        {
            @Nullable GuiItem possibleItem = page.getItemAt(slot);
            if (possibleItem == null)
                continue;
            items.add(possibleItem);
        }

        GuiDragEvent guiDragEvent = new GuiDragEvent(
                context,
                event.getType(),
                items,
                newItems,
                event.getOldCursor(),
                event.getCursor()
        );

        Bukkit.getPluginManager().callEvent(guiDragEvent);
        event.setCancelled(guiDragEvent.isCancelled());
    }
}
