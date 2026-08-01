package self.starvern.ultimateuserinterface.gui.region;

import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.gui.GuiItem;
import self.starvern.ultimateuserinterface.item.ItemTemplate;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *     A {@link GuiRegion} where the {@link GuiItem}s can be shifted around visually.
 *     Useful for lists. General case of {@link PaginatedGuiRegion}
 * </p>
 * @since 0.8.0
 */
public class ScrollingGuiRegion extends GuiRegion
{
    protected final int step;
    protected List<GuiItem> content = List.of();
    protected int offset = 0;

    public ScrollingGuiRegion(String id, ItemTemplate template, List<Integer> slots, int step)
    {
        super(id, template, slots);
        this.step = step;
    }

    public ScrollingGuiRegion(String id, ItemTemplate template, List<Integer> slots)
    {
        this(id, template, slots, 1);
    }

    public void setContent(List<GuiItem> content)
    {
        this.content = List.copyOf(content);
    }

    public void advance()
    {
        offset = Math.min(offset + step, Math.max(0, content.size() - slots.size()));
    }

    public void retreat()
    {
        offset = Math.max(offset - step, 0);
    }

    @Override
    public Map<Integer, GuiItem> render(GuiContext context)
    {
        Map<Integer, GuiItem> result = new HashMap<>();
        for (int i = 0; i < slots.size(); i++)
        {
            int index = offset + i;
            if (index >= content.size()) break;
            result.put(slots.get(i), content.get(index));
        }
        return result;
    }
}
