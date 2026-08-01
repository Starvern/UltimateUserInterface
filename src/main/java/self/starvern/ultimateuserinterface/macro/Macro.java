package self.starvern.ultimateuserinterface.macro;

import org.bukkit.NamespacedKey;
import self.starvern.ultimateuserinterface.api.GuiEvent;

public abstract class Macro
{
    /**
     * Format: "[namespace:value]"
     * @return This {@link Macro}'s prefix used for actions.
     * @since 0.8.0
     */
    public String getPrefix()
    {
        return "[" + this.getKey().toString() + "]";
    }

    abstract public NamespacedKey getKey();

    abstract public void run(GuiEvent event, GuiAction action);
}
