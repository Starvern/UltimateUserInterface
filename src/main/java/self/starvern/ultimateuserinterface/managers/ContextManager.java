package self.starvern.ultimateuserinterface.managers;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.GuiContext;

import java.util.HashMap;
import java.util.Map;

public class ContextManager
{
    private final Map<Player, GuiContext> contexts = new HashMap<>();

    public void add(GuiContext context)
    {
        this.contexts.put(context.getPlayer(), context);
    }

    public void remove(GuiContext context)
    {
        this.contexts.remove(context.getPlayer());
    }

    public @Nullable GuiContext getContext(Player player)
    {
        return contexts.get(player);
    }
}
