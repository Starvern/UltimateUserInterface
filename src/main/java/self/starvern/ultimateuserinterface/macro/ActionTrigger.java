package self.starvern.ultimateuserinterface.macro;

import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.Nullable;

public class ActionTrigger
{
    private final ActionType type;
    private final @Nullable NamespacedKey key;

    public ActionTrigger(ActionType type)
    {
        this.type = type;
        this.key = null;
    }

    public ActionTrigger(ActionType type, @Nullable NamespacedKey key)
    {
        this.type = type;
        this.key = key;
    }

    /**
     * @return The type of event.
     * @since 0.5.0
     */
    public ActionType getType()
    {
        return this.type;
    }

    /**
     * @return The additional {@link NamespacedKey} of event
     *          (for {@link self.starvern.ultimateuserinterface.api.GuiCustomEvent}).
     * @since 0.5.0
     */
    public @Nullable NamespacedKey getKey()
    {
        return this.key;
    }
}
