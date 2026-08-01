package self.starvern.ultimateuserinterface.macro.impl;

import org.bukkit.NamespacedKey;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.api.GuiEvent;
import self.starvern.ultimateuserinterface.macro.GuiAction;
import self.starvern.ultimateuserinterface.macro.Macro;
import self.starvern.ultimateuserinterface.parser.ComponentParser;

public class PlayerMessageMacro extends Macro
{
    private final NamespacedKey key;

    public PlayerMessageMacro(UUI api)
    {
        this.key = api.getInternalKey("message");
    }

    @Override
    public NamespacedKey getKey()
    {
        return this.key;
    }

    @Override
    public void run(GuiEvent event, GuiAction action)
    {
        String message = String.join(" ", action.getArguments());
        event.getContext().getPlayer().sendMessage(ComponentParser.parse(message));
    }
}
