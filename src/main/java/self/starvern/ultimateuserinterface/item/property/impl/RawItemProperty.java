package self.starvern.ultimateuserinterface.item.property.impl;

import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.item.property.ItemProperty;

import java.util.function.Consumer;

/**
 * <p>
 *     A direct way to modify an {@link ItemStack} provided at convenience.
 *     Note: This should only be used temporarily or for testing purposes.
 *           Should be fully implemented within the {@link ItemProperty} system.
 * </p>
 * @since 0.8.0
 */
public class RawItemProperty extends ItemProperty<Consumer<ItemStack>>
{
    public RawItemProperty(@Nullable Consumer<ItemStack> value)
    {
        super(value);
    }

    @Override
    public ItemStack apply(ItemStack itemStack, GuiContext context)
    {
        if (this.getValue() == null) return itemStack;
        this.getValue().accept(itemStack);
        return itemStack;
    }
}