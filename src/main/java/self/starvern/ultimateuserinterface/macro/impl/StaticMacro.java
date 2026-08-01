package self.starvern.ultimateuserinterface.macro.impl;

import org.bukkit.NamespacedKey;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.api.GuiClickEvent;
import self.starvern.ultimateuserinterface.api.GuiDragEvent;
import self.starvern.ultimateuserinterface.api.GuiEvent;
import self.starvern.ultimateuserinterface.macro.GuiAction;
import self.starvern.ultimateuserinterface.macro.Macro;

public class StaticMacro extends Macro
{
    private final NamespacedKey key;

    public StaticMacro(UUI api)
    {
        this.key = api.getInternalKey("static");
    }

    @Override
    public NamespacedKey getKey()
    {
        return this.key;
    }

    @Override
    public void run(GuiEvent event, GuiAction action)
    {
        if (event instanceof GuiClickEvent clickEvent)
            clickEvent.setCancelled(true);
        if (event instanceof GuiDragEvent dragEvent)
            dragEvent.setCancelled(true);
    }
}
