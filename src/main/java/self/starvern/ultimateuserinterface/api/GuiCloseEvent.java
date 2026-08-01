package self.starvern.ultimateuserinterface.api;

import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import self.starvern.ultimateuserinterface.context.GuiContext;

public class GuiCloseEvent extends GuiEvent
{
    private static final HandlerList handlers = new HandlerList();

    public GuiCloseEvent(@NotNull GuiContext context)
    {
        super(context);
    }

    @NotNull
    @Override
    public HandlerList getHandlers()
    {
        return handlers;
    }

    @NotNull
    public static HandlerList getHandlerList()
    {
        return handlers;
    }
}
