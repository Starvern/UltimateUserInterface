package self.starvern.ultimateuserinterface.gui;

import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.api.GuiEvent;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.item.ItemTemplate;
import self.starvern.ultimateuserinterface.item.property.ItemProperty;
import self.starvern.ultimateuserinterface.macro.GuiAction;

import java.util.*;
import java.util.stream.Collectors;

public class GuiItem
{
    private final String id;
    private final ItemTemplate template;
    private final List<GuiAction> actions;

    private final List<ItemProperty<?>> overrides = new ArrayList<>();

    public GuiItem(String id, ItemTemplate template)
    {
        this.id = id;
        this.template = template;
        this.actions = new ArrayList<>(this.template.getActions());
    }

    public String getId()
    {
        return this.id;
    }

    public @Nullable ItemStack render(GuiContext context)
    {
        Set<Class<?>> overriddenTypes = this.overrides.stream()
                .map(ItemProperty::getClass)
                .collect(Collectors.toSet());

        List<? extends ItemProperty<?>> fieldProperties = this.template.resolveProperties(context).stream()
                .filter(property -> !overriddenTypes.contains(property.getClass()))
                .toList();

        List<ItemProperty<?>> allProperties = new ArrayList<>(fieldProperties);
        allProperties.addAll(this.overrides);
        allProperties.sort(Comparator.comparing(ItemProperty::getPriority));

        ItemStack itemStack = ItemStack.of(Material.STONE);
        for (ItemProperty<?> property : allProperties)
            itemStack = property.apply(itemStack, context);

        return itemStack;
    }

    public void addOverride(ItemProperty<?> property)
    {
        this.overrides.removeIf(existing -> existing.getClass().equals(property.getClass()));
        this.overrides.add(property);
    }

    public void clearOverrides()
    {
        this.overrides.clear();
    }

    /**
     * @return A mutable reference to this item's actions.
     * @since 0.8.0
     */
    public List<GuiAction> getActions()
    {
        return this.actions;
    }

    public void executeActions(GuiEvent event)
    {
        // prevent any possible ConcurrentModificationExceptions
        for (GuiAction action : new ArrayList<>(this.actions))
            action.execute(event);
    }
}
