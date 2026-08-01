package self.starvern.ultimateuserinterface.macro.impl;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.UUIPlugin;
import self.starvern.ultimateuserinterface.api.GuiClickEvent;
import self.starvern.ultimateuserinterface.api.GuiDragEvent;
import self.starvern.ultimateuserinterface.api.GuiEvent;
import self.starvern.ultimateuserinterface.gui.GuiItem;
import self.starvern.ultimateuserinterface.hooks.PlaceholderAPIHook;
import self.starvern.ultimateuserinterface.item.property.impl.MaterialProperty;
import self.starvern.ultimateuserinterface.macro.GuiAction;
import self.starvern.ultimateuserinterface.macro.Macro;

public class SetMaterialMacro extends Macro
{
    private final NamespacedKey key;
    private final UUIPlugin plugin;

    public SetMaterialMacro(UUI api)
    {
        this.key = api.getInternalKey("set_material");
        this.plugin = api.getPlugin();
    }

    @Override
    public NamespacedKey getKey()
    {
        return this.key;
    }

    @Override
    public void run(GuiEvent event, GuiAction action)
    {
        if (action.getArguments().isEmpty())
        {
            event.getContext().getLogger()
                    .warning("No arguments passed to macro. Usage: [set_material] <material>");
            return;
        }

        String rawMaterial = action.getArguments().getFirst();
        String materialName = PlaceholderAPIHook.parse(event.getContext().getPlayer(), rawMaterial);
        @Nullable Material material = Material.matchMaterial(
                materialName
        );

        if (material == null)
        {
            event.getContext().getLogger()
                    .warning("Invalid material: " + materialName + " (" + rawMaterial + ")");
            return;
        }

        if (event instanceof GuiClickEvent clickEvent)
            clickEvent.getItem().addOverride(new MaterialProperty(material));
        else if (event instanceof GuiDragEvent dragEvent)
        {
            for (GuiItem item : dragEvent.getItems())
                item.addOverride(new MaterialProperty(material));
        }
        else
            return;

        event.getContext().getOpenPage().refresh(event.getContext());
    }
}
