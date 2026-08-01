package self.starvern.ultimateuserinterface.item.field;

import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.hooks.PlaceholderAPIHook;

public abstract class AbstractStringItemField<T> extends ItemField<T>
{
    public AbstractStringItemField(ConfigurationSection section, NamespacedKey key, ContextPriority priority)
    {
        super(
                section,
                key,
                priority
        );
    }

    private String parsed(String text, Player player)
    {
        return PlaceholderAPIHook.parse(player, text);
    }

    protected @Nullable String resolveString(GuiContext context)
    {
        String path = (this.key.namespace().equalsIgnoreCase("ultimateuserinterface"))
                      ? this.key.value()
                      : this.key.toString();

        if (section.isString(path))
            return parsed(section.getString(path), context.getPlayer());
        if (section.isInt(path))
            return parsed(String.valueOf(section.getInt(path)), context.getPlayer());
        if (section.isDouble(path))
            return parsed(String.valueOf(section.getDouble(path)), context.getPlayer());
        if (section.isBoolean(path))
            return parsed(String.valueOf(section.getBoolean(path)), context.getPlayer());

        // cannot format as String
        return null;
    }

    @Override
    public @Nullable T resolve(GuiContext context)
    {
        String resolved = resolveString(context);
        return resolved == null ? null : parse(resolved);
    }

    abstract public @Nullable T parse(String resolvedString);
}
