package self.starvern.ultimateuserinterface.registry;

import org.bukkit.NamespacedKey;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.macro.Macro;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

public class MacroRegistry
{
    private final Logger logger = Logger.getLogger("UUI:MacroRegistry");
    private final Map<NamespacedKey, Macro> macros = new HashMap<>();

    private final UUI api;

    public MacroRegistry(UUI api)
    {
        this.api = api;
    }

    public Logger getLogger()
    {
        return logger;
    }

    public void register(Macro macro)
    {
        this.macros.put(macro.getKey(), macro);
    }

    public @Nullable Macro getMacro(String macroPrefix)
    {
        String namespacedString = macroPrefix
                .replace("[", "")
                .replace("]", "");
        return this.getMacro(this.api.rebuildKey(namespacedString));
    }

    public @Nullable Macro getMacro(@Nullable NamespacedKey key)
    {
        return this.macros.get(key);
    }
}
