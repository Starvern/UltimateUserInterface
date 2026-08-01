package self.starvern.ultimateuserinterface.macro;

import com.google.common.collect.ImmutableList;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.api.GuiCustomEvent;
import self.starvern.ultimateuserinterface.api.GuiEvent;

import java.util.ArrayList;
import java.util.List;

public class GuiAction
{
    private final Macro macro;
    private final ActionTrigger trigger;
    private final String raw;
    private final List<String> arguments;

    public GuiAction(Macro macro, ActionTrigger trigger, String raw)
    {
        this.macro = macro;
        this.trigger = trigger;
        this.raw = raw;
        List<String> buffer = List.of(this.raw.split(" "));
        this.arguments = new ArrayList<>(buffer.subList(1, buffer.size()));
    }

    public Macro getMacro()
    {
        return this.macro;
    }

    public ActionTrigger getTrigger()
    {
        return this.trigger;
    }

    public String getRaw()
    {
        return this.raw;
    }

    /**
     * @return An immutable copy of the arguments.
     * @since 0.8.0
     */
    public List<String> getArguments()
    {
        return ImmutableList.copyOf(this.arguments);
    }

    /**
     * Clears and sets all new arguments.
     * @param newArgs The new arguments to set.
     * @since 0.8.0
     */
    public void setArguments(List<String> newArgs)
    {
        this.arguments.clear();
        this.arguments.addAll(newArgs);
    }

    /**
     * @param event The event to execute.
     * @since 0.8.0
     */
    public void execute(@NotNull GuiEvent event)
    {
        if (!this.trigger.getType().getEventClass().equals(event.getClass()))
            return;

        if (!(event instanceof GuiCustomEvent customEvent))
        {
            this.macro.run(event, this);
            return;
        }

        @Nullable NamespacedKey eventKey = customEvent.getKey();
        @Nullable NamespacedKey actionKey = this.trigger.getKey();

        if (eventKey == null || actionKey == null) return;

        if (actionKey.equals(eventKey))
            this.macro.run(event, this);
    }
}
