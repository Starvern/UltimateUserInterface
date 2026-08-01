package self.starvern.ultimateuserinterface.item.property;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.context.GuiContext;

/**
 * <p>
 *     Manages application of various properties onto
 *     an {@link org.bukkit.inventory.ItemStack}.
 * </p>
 * @param <T> The type of value to require.
 */
public abstract class ItemProperty<T>
{
    protected final @Nullable T value;
    protected final ContextPriority priority;

    public ItemProperty(@Nullable T value)
    {
        this.value = value;
        this.priority = ContextPriority.NORMAL;
    }

    public ItemProperty(@Nullable T value, ContextPriority priority)
    {
        this.value = value;
        this.priority = priority;
    }

    public @Nullable T getValue()
    {
        return value;
    }

    public ContextPriority getPriority()
    {
        return priority;
    }

    /**
     * @param itemStack The {@link ItemStack} that is being mutated.
     * @param context The {@link GuiContext} for placeholder parsing.
     * @return The new mutated {@link ItemStack}.
     * @since 0.8.0
     */
    abstract public ItemStack apply(ItemStack itemStack, GuiContext context);
}
