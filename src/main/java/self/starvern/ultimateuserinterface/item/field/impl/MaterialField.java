package self.starvern.ultimateuserinterface.item.field.impl;

import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.configuration.ConfigurationSection;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.item.field.AbstractStringItemField;

public class MaterialField extends AbstractStringItemField<Material>
{
    public MaterialField(ConfigurationSection section, NamespacedKey key, ContextPriority priority)
    {
        super(
                section,
                key,
                priority
        );
    }

    @Override
    public @Nullable Material parse(@Nullable String materialName)
    {
        if (materialName == null)
            return null;

        @Nullable Material material = Material.matchMaterial(materialName);

        if (material != null && !material.isItem())
            return null;

        return material;
    }
}
