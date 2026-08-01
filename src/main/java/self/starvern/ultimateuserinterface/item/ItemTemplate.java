package self.starvern.ultimateuserinterface.item;

import org.bukkit.Material;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.context.GuiContext;
import self.starvern.ultimateuserinterface.item.field.ItemField;
import self.starvern.ultimateuserinterface.item.property.ItemProperty;
import self.starvern.ultimateuserinterface.macro.ActionTrigger;
import self.starvern.ultimateuserinterface.macro.ActionType;
import self.starvern.ultimateuserinterface.macro.GuiAction;
import self.starvern.ultimateuserinterface.macro.Macro;
import self.starvern.ultimateuserinterface.registry.FieldRegistry;
import self.starvern.ultimateuserinterface.registry.MacroRegistry;

import java.util.*;

/**
 * <p>
 *     Responsible for building {@link ItemStack}(s) from the {@link FieldRegistry}
 * </p>
 * @since 0.8.0
 */
public class ItemTemplate
{
    private final FieldRegistry fieldRegistry;
    private final MacroRegistry macroRegistry;
    private final ConfigurationSection section;

    public ItemTemplate(
            FieldRegistry fieldRegistry,
            MacroRegistry macroRegistry,
            ConfigurationSection section
    ) {
        this.fieldRegistry = fieldRegistry;
        this.macroRegistry = macroRegistry;
        this.section = section;
    }

    /**
     * @param context The {@link GuiContext} to build for.
     * @return A built {@link ItemStack}, or null.
     * @since 0.7.0
     */
    public @Nullable ItemStack build(GuiContext context)
    {
        ItemStack itemStack = ItemStack.of(Material.STONE); // default material

        ConfigurationSection templateSection = this.section.getConfigurationSection("template");

        if (!this.section.isConfigurationSection("template") || templateSection == null)
        {
            context.getLogger().warning("No template found for item: " + this.section.getName());
            return null;
        }

        List<? extends ItemField<?>> fields = templateSection.getKeys(false).stream()
                .map(key -> {
                    @Nullable ItemField<?> field = this.fieldRegistry.createField(key, templateSection);

                    if (field == null)
                        context.getLogger().warning("Unknown/invalid field key: " + key);

                    return field;
                })
                .filter(Objects::nonNull)
                .sorted(Comparator.comparing(ItemField::getPriority))
                .toList();

        for (ItemField<?> field : fields)
        {
            @Nullable ItemProperty<?> property = this.fieldRegistry
                    .transform(field, context);
            if (property == null)
                continue;
            itemStack = property.apply(itemStack, context);
        }

        return itemStack;
    }

    // ItemTemplate — new method, alongside or replacing build()
    public List<? extends ItemProperty<?>> resolveProperties(GuiContext context)
    {
        ConfigurationSection templateSection = this.section.getConfigurationSection("template");

        if (!this.section.isConfigurationSection("template") || templateSection == null)
        {
            context.getLogger().warning("No template found for item: " + this.section.getName());
            return null;
        }

        return templateSection.getKeys(false).stream()
                .map(key -> {
                    ItemField<?> field = this.fieldRegistry.createField(key, templateSection);
                    if (field == null)
                    {
                        context.getLogger().warning("Unknown/invalid field key: " + key);
                        return null;
                    }
                    return this.fieldRegistry.transform(field, context);
                })
                .filter(Objects::nonNull)
                .toList();   // no sorting here — GuiItem will sort the merged set
    }

    public List<GuiAction> getActions()
    {
        List<GuiAction> actions = new ArrayList<>();
        ConfigurationSection actionSection = this.section.getConfigurationSection("actions");
        if (!this.section.isConfigurationSection("actions") || actionSection == null)
            return actions;

        for (String key : actionSection.getKeys(false))
        {
            @Nullable ActionType actionType = ActionType.match(key);
            if (!actionSection.isList(key) || actionType == null)
                continue;

            ActionTrigger trigger = new ActionTrigger(actionType);

            List<String> rawActions = actionSection.getStringList(key);
            actions.addAll(buildActions(trigger, rawActions));
        }

        return actions;
    }

    /**
     * Checks if the given section can be turned into an {@link ItemTemplate}.
     * @param section The {@link ConfigurationSection} to check.
     * @return true, if the section contains the required keys.
     * @since 0.8.0
     */
    public static boolean canTemplate(ConfigurationSection section)
    {
        return section.getKeys(false).contains("material");
    }

    private List<GuiAction> buildActions(ActionTrigger trigger, List<String> rawActions)
    {
        List<GuiAction> actions = new ArrayList<>();

        for (String rawAction : rawActions)
        {
            String[] args = rawAction.split(" ");
            @Nullable Macro macro = this.macroRegistry.getMacro(args[0]);
            if (macro == null)
            {
                macroRegistry.getLogger().warning("Unknown/invalid macro: " + args[0]);
                continue;
            }

            actions.add(new GuiAction(macro, trigger, rawAction));
        }

        return actions;
    }
}
