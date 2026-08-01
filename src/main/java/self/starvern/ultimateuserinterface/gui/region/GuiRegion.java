package self.starvern.ultimateuserinterface.gui.region;

import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiItem;
import self.starvern.ultimateuserinterface.item.ItemTemplate;

import java.util.List;
import java.util.Map;

/**
 * <p>
 *     An arbitrarily shaped and sized region within an inventory.
 * </p>
 * @since 0.8.0
 */
public abstract class GuiRegion
{
    protected final String id;
    protected final ItemTemplate template;
    protected final List<Integer> slots;

    protected GuiRegion(String id, ItemTemplate template, List<Integer> slots)
    {
        this.id = id;
        this.template = template;
        this.slots = slots;
    }

    public boolean containsSlot(int slot)
    {
        return slots.contains(slot);
    }

    public String getId()
    {
        return this.id;
    }

    public ItemTemplate getTemplate()
    {
        return this.template;
    }

    /**
     * Renders all {@link GuiItem}s within the region.
     * @param context The {@link GuiContext} to render for.
     * @return A {@link Map} with a {@link GuiItem} for every defined slot.
     * @since 0.8.0
     */
    public abstract Map<Integer, GuiItem> render(GuiContext context);
}
