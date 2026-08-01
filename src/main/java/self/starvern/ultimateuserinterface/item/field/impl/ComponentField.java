package self.starvern.ultimateuserinterface.item.field.impl;

import net.kyori.adventure.text.Component;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.item.field.AbstractStringItemField;
import self.starvern.ultimateuserinterface.parser.ComponentParser;

public class ComponentField extends AbstractStringItemField<Component>
{
    public ComponentField(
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
    public @Nullable Component parse(@Nullable String resolvedString)
    {
        if (resolvedString == null)
            return null;
        return ComponentParser.parse(resolvedString);
    }
}
