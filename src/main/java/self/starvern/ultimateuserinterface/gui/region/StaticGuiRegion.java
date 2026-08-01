package self.starvern.ultimateuserinterface.gui.region;

import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiItem;
import self.starvern.ultimateuserinterface.item.ItemTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *     A {@link GuiRegion} with a single {@link GuiItem} definition.
 *     This is the default for basic configurations.
 * </p>
 * @since 0.8.0
 */
public class StaticGuiRegion extends GuiRegion
{
    private final Map<Integer, GuiItem> currentItems;

    public StaticGuiRegion(String id, ItemTemplate template, List<Integer> slots)
    {
        super(id, template, slots);
        this.currentItems = new HashMap<>();
        for (int slot : this.slots)
            this.currentItems.put(slot, new GuiItem(this.id, this.template));
    }

    @Override
    public Map<Integer, GuiItem> render(GuiContext context)
    {
        return Map.copyOf(currentItems);
    }
}
