package self.starvern.ultimateuserinterface.api;

import org.bukkit.event.Event;
import org.bukkit.event.HandlerList;
import org.jetbrains.annotations.NotNull;
import self.starvern.ultimateuserinterface.context.GuiContext;

public class GuiEvent extends Event
{
    private static final HandlerList handlers = new HandlerList();

    private final @NotNull GuiContext context;

    public GuiEvent(@NotNull GuiContext context)
    {
        this.context = context;
    }

    @NotNull
    public GuiContext getContext()
    {
        return this.context;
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
