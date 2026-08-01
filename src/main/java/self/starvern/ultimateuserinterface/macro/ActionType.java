package self.starvern.ultimateuserinterface.macro;

import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.api.*;

import java.util.Locale;

public enum ActionType
{
    CLICK(GuiClickEvent.class),
    DRAG(GuiDragEvent.class),
    OPEN(GuiOpenEvent.class),
    CLOSE(GuiCloseEvent.class),
    TICK(GuiTickEvent.class),
    CUSTOM(GuiCustomEvent.class);

    private final Class<? extends GuiEvent> eventClass;

    ActionType(Class<? extends GuiEvent> eventClass)
    {
        this.eventClass = eventClass;
    }

    public Class<? extends GuiEvent> getEventClass()
    {
        return this.eventClass;
    }

    @Override
    public String toString()
    {
        return super.toString().toLowerCase(Locale.ROOT);
    }

    /**
     * Converts input to upper case and attempts to call {@link ActionType#valueOf(String)}.
     * @param input The input to attempt to convert.
     * @return An {@link ActionType}, or null if conversion failed.
     * @since 0.8.0
     */
    public static @Nullable ActionType match(String input)
    {
        try
        {
            return ActionType.valueOf(input.toUpperCase(Locale.ROOT));
        }
        catch (IllegalArgumentException e)
        {
            return null;
        }
    }
}
