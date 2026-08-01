package self.starvern.ultimateuserinterface.item.field.impl;

import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.item.field.AbstractStringItemField;

/**
 * <p>
 *     Exists as a simple usable version of
 *     {@link AbstractStringItemField}.
 * </p>
 * @since 0.8.0
 */
public class StringItemField extends AbstractStringItemField<String>
{
    public StringItemField(
            ConfigurationSection section,
            NamespacedKey key,
            ContextPriority priority
    )
    {
        super(
                section,
                key,
                priority
        );
    }

    @Override
    public @Nullable String parse(String resolvedString)
    {
        return resolvedString;
    }
}
