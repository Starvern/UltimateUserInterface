package self.starvern.ultimateuserinterface.gui;

import com.google.common.collect.ImmutableList;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.logging.Logger;

public class Gui
{
    private final String id;
    private final String title;
    private final @Nullable String permission;
    private final List<GuiPage> pages;
    private final Logger logger;
    private final int refreshRateTicks;

    public Gui(
            String id,
            String title,
            @Nullable String permission,
            List<GuiPage> pages,
            int refreshRateTicks
    )
    {
        this.id = id;
        this.title = title;
        this.permission = permission;
        this.pages = pages;
        this.logger = Logger.getLogger("UUI:" + this.id);
        this.refreshRateTicks = refreshRateTicks;
    }

    public String getId()
    {
        return id;
    }

    public String getTitle()
    {
        return this.title;
    }

    public @Nullable String getPermission()
    {
        return permission;
    }

    public Logger getLogger()
    {
        return this.logger;
    }

    /**
     * @return The refresh rate (in ticks) of this page.
     * @since 0.8.0
     */
    public int getRefreshRateTicks()
    {
        return this.refreshRateTicks;
    }

    public List<GuiPage> getPages()
    {
        return ImmutableList.copyOf(this.pages);
    }

    public GuiPage getPage(int index)
    {
        return this.pages.get(this.clamp(index));
    }

    private int clamp(int page)
    {
        int maxIndex = Math.max(this.getPages().size() - 1, 0);
        return Math.min(Math.max(page, 0), maxIndex);
    }
}
