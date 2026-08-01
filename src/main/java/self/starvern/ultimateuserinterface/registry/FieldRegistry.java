package self.starvern.ultimateuserinterface.registry;

import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.item.field.ItemField;
import self.starvern.ultimateuserinterface.item.property.ItemProperty;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/**
 * <p>
 *     Uses a functional interface as a factory pattern to
 *     hold {@link ItemField}'s and their corresponding {@link NamespacedKey}.
 * </p>
 * @since 0.8.0
 */
public class FieldRegistry
{
    private final Logger logger = Logger.getLogger("UUI:FieldRegistry");
    private final Map<NamespacedKey, FieldFactory<?>> factories = new HashMap<>();

    private final UUI api;

    public FieldRegistry(UUI api)
    {
        this.api = api;
    }

    /**
     * Register a new {@link ItemField} with the registry.
     * @param key The {@link NamespacedKey} your field will use.
     * @param creator The constructor to your {@link ItemField}.
     * @param priority The {@link ContextPriority} for your field.
     * @since 0.8.0
     */
    public <T> void register(
            @Nullable NamespacedKey key,
            FieldCreator<T> creator,
            PropertyTransformation<T> transform,
            ContextPriority priority
    ) {
        if (key == null)
        {
            this.logger.warning("Attempted to register an ItemField with a null key or invalid key.");
            return;
        }
        this.factories.put(key, new FieldFactory<>(priority, creator, transform));
        this.logger.info("Registered new ItemField: " +  key);
    }

    /**
     * Register a new {@link ItemField} with the registry.
     * @param namespacedString The {@link String} representation of the {@link NamespacedKey} your field will use.
     * @param creator The constructor to your {@link ItemField}.
     * @param priority The {@link ContextPriority} for your field.
     * @since 0.8.0
     */
    public <T> void register(
            String namespacedString,
            FieldCreator<T> creator,
            PropertyTransformation<T> transform,
            ContextPriority priority
    ) {
        this.register(this.api.rebuildKey(namespacedString), creator, transform, priority);
    }

    /**
     * Creates a new field from the provided section based on the key.
     * @param key The {@link NamespacedKey} where the field is stored.
     * @param section The {@link ConfigurationSection} to read from.
     * @return The newly constructed {@link ItemField}, or null.
     * @since 0.8.0
     */
    public @Nullable ItemField<?> createField(@Nullable NamespacedKey key, ConfigurationSection section)
    {
        @Nullable FieldFactory<?> fieldFactory = this.factories.get(key);
        if (fieldFactory == null)
            return null;
        return fieldFactory.creator.create(section, key, fieldFactory.priority);
    }

    @SuppressWarnings("unchecked")
    public @Nullable <T> ItemProperty<T> transform(@Nullable ItemField<T> field, GuiContext context)
    {
        if (field == null)
            return null;
        @Nullable FieldFactory<T> fieldFactory = (FieldFactory<T>) this.factories.get(field.getKey());
        if (fieldFactory == null)
            return null;

        return fieldFactory.transform.create(field.resolve(context));
    }

    /**
     * Creates a new field from the provided section based on the key.
     * @param namespacedString The {@link String} representation of the {@link NamespacedKey} where the field is stored.
     * @param section The {@link ConfigurationSection} to read from.
     * @return The newly constructed {@link ItemField}, or null.
     * @since 0.8.0
     */
    public @Nullable ItemField<?> createField(String namespacedString, ConfigurationSection section)
    {
        return this.createField(this.api.rebuildKey(namespacedString), section);
    }

    public record FieldFactory<T>(
            ContextPriority priority,
            FieldCreator<T> creator,
            PropertyTransformation<T> transform
    ) {}

    @FunctionalInterface
    public interface FieldCreator<T>
    {
        ItemField<T> create(
                ConfigurationSection section,
                NamespacedKey key,
                ContextPriority priority
        );
    }

    @FunctionalInterface
    public interface PropertyTransformation<T>
    {
        ItemProperty<T> create(T value);
    }
}
