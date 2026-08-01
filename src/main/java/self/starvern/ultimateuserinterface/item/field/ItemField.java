package self.starvern.ultimateuserinterface.item.field;

import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.context.GuiContext;

/**
 * Converts raw data read from a config into typed data.
 * @param <T> The typed data.
 * @since 0.8.0
 */
public abstract class ItemField<T>
{
    protected final ConfigurationSection section;
    protected final NamespacedKey key;
    protected final ContextPriority priority;

    public ItemField(ConfigurationSection section, NamespacedKey key, ContextPriority priority)
    {
        this.section = section;
        this.key = key;
        this.priority = priority;
    }

    /**
     * @return The priority of this field type.
     * @since 0.8.0
     */
    public final ContextPriority getPriority()
    {
        return this.priority;
    }

    /**
     * @return The key / path this field uses.
     * @since 0.8.0
     */
    public final NamespacedKey getKey()
    {
        return this.key;
    }

    /**
     * <p>
     *     Reads from the {@link ConfigurationSection} at the given {@link NamespacedKey}
     *     and produces a usable placeholder-parsed and resolved output {@link T}.
     * </p>
     * @param context The {@link GuiContext} to parse placeholders for.
     * @return The parsed value as {@link T}, or null.
     * @since 0.8.0
     */
    abstract public @Nullable T resolve(GuiContext context);
}
