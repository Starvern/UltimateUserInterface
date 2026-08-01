package self.starvern.ultimateuserinterface.api;

import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.NotNull;
import self.starvern.ultimateuserinterface.context.GuiContext;

public class GuiCustomEvent extends GuiEvent
{
    private final NamespacedKey key;

    public GuiCustomEvent(
            @NotNull GuiContext context,
            @NotNull NamespacedKey key
    )
    {
        super(context);
        this.key = key;
    }

    /**
     * @return The {@link NamespacedKey} / name of this event.
     * @since 0.8.0
     */
    public NamespacedKey getKey()
    {
        return this.key;
    }
}