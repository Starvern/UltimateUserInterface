package self.starvern.ultimateuserinterface.item.property.impl;

import net.kyori.adventure.text.Component;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.item.property.ItemProperty;

public class CustomNameProperty extends ItemProperty<Component>
{
    public CustomNameProperty(@Nullable Component value)
    {
        super(value);
    }

    @Override
    public ItemStack apply(ItemStack itemStack, GuiContext context)
    {
        if (this.value == null)
            return itemStack;
        itemStack.editMeta(meta -> meta.customName(this.value));
        return itemStack;
    }
}
