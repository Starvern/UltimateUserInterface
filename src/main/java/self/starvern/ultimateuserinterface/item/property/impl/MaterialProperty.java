package self.starvern.ultimateuserinterface.item.property.impl;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import self.starvern.ultimateuserinterface.context.ContextPriority;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.item.property.ItemProperty;

public class MaterialProperty extends ItemProperty<Material>
{
    public MaterialProperty(Material value)
    {
        // material determines an item's meta.
        // for example, AIR has no meta, so changing material from
        // air to a new material will lose meta if this field is applied last.
        super(value, ContextPriority.HIGHEST);
    }

    @Override
    public ItemStack apply(ItemStack itemStack, GuiContext context)
    {
        if (this.value == null)
            return itemStack;
        if (itemStack.isEmpty())
            return ItemStack.of(this.value);
        return itemStack.withType(this.value);
    }
}
