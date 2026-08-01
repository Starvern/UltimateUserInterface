package self.starvern.ultimateuserinterface.gui.region;

import self.starvern.ultimateuserinterface.item.ItemTemplate;

import java.util.List;

/**
 * <p>
 *     A special case of {@link ScrollingGuiRegion} where step size is
 *     the entire size of the region. Behaves like normal paging.
 * </p>
 * @since 0.8.0
 */
public class PaginatedGuiRegion extends ScrollingGuiRegion
{
    public PaginatedGuiRegion(String id, ItemTemplate template, List<Integer> slots)
    {
        super(id, template, slots, slots.size());
    }

    public void setPage(int page)
    {
        this.offset = this.clamp(page) * slots.size();
    }

    public int getPageCount()
    {
        if (slots.isEmpty())
            return 0;
        // integer division rounds down, use Math.ceil to round up
        return (int) Math.ceil((double) content.size() / slots.size());
    }

    private int clamp(int page)
    {
        int maxIndex = Math.max(this.getPageCount() - 1, 0);
        return Math.min(Math.max(page, 0), maxIndex);
    }
}