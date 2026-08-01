package self.starvern.ultimateuserinterface.events;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.*;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.api.GuiClickEvent;
import self.starvern.ultimateuserinterface.api.GuiClickType;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiItem;
import self.starvern.ultimateuserinterface.gui.GuiPage;

public class InventoryClickListener implements Listener
{
    private final UUI api;

    public InventoryClickListener(UUI api)
    {
        this.api = api;
    }

    @EventHandler
    public void onInventoryClickEvent(InventoryClickEvent event)
    {
        InventoryView view = event.getView();
        Inventory topInventory = view.getTopInventory();

        if (!(event.getWhoClicked() instanceof Player player))
            return;

        boolean outside = event.getSlotType().equals(InventoryType.SlotType.OUTSIDE);
        Inventory clickedInventory = view.getInventory(event.getRawSlot());

        boolean insidePage = !outside
                && clickedInventory != null
                && clickedInventory.getHolder() instanceof GuiPage;

        if (!(topInventory.getHolder() instanceof GuiPage page))
            return;

        @Nullable GuiContext context = this.api.getContextManager().getContext(player);

        if (context == null)
        {
            event.setCancelled(true);
            this.api.getLogger().warning("Player inside GUI without context.");
            player.closeInventory();
            return;
        }

        ItemStack currentItem = event.getCurrentItem();
        ItemStack cursor = event.getCursor();

        GuiClickType guiClickType = getGuiClickType(currentItem, cursor);
        ClickType clickType = event.getClick();
        InventoryAction action = event.getAction();

        @Nullable GuiItem guiItem = page.getItemAt(event.getRawSlot());

        GuiClickEvent clickEvent = new GuiClickEvent(
                context, clickType, guiItem, currentItem, cursor,
                action, guiClickType, event.getSlot(), insidePage, outside
        );

        if (action.equals(InventoryAction.COLLECT_TO_CURSOR) && topInventory.containsAtLeast(cursor, 1))
        {
            ItemStack[] contents = topInventory.getStorageContents();

            for (int itemIndex = 0; itemIndex < contents.length; itemIndex++)
            {
                ItemStack item = contents[itemIndex];
                if (item == null || !item.isSimilar(cursor)) continue;

                @Nullable GuiItem indexedItem = page.getItemAt(itemIndex);

                clickEvent = new GuiClickEvent(
                        context, clickType, indexedItem, item, cursor,
                        InventoryAction.COLLECT_TO_CURSOR, GuiClickType.TAKE,
                        event.getSlot(), insidePage, outside
                );
            }
        }

        Bukkit.getPluginManager().callEvent(clickEvent);
        event.setCancelled(clickEvent.isCancelled());

        // prevent duplication on any non-cancelled itemstack-mutating items.
        if (!clickEvent.isCancelled() && guiItem != null)
            page.vacate(event.getSlot());
    }

    private static @NotNull GuiClickType getGuiClickType(ItemStack currentItem, ItemStack cursor)
    {
        boolean itemAir = currentItem == null || currentItem.isEmpty();
        boolean cursorAir = cursor.isEmpty();

        if (itemAir && cursorAir) return GuiClickType.EMPTY;
        if (!itemAir && cursorAir) return GuiClickType.TAKE;
        if (itemAir && !cursorAir) return GuiClickType.PUT;
        return GuiClickType.SWAP;
    }
}