package self.starvern.ultimateuserinterface.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import self.starvern.ultimateuserinterface.UUI;
import self.starvern.ultimateuserinterface.gui.Gui;

public class InterfaceCommand
{
    public static LiteralArgumentBuilder<CommandSourceStack> createCommand(UUI api)
    {
        return Commands.literal("interface")
                .requires(src -> src.getSender().hasPermission("uui.command.interface"))
                .then(Commands.literal("reload")
                        .requires(src -> src.getSender()
                                .hasPermission("uui.command.interface.reload")
                        )
                        .executes(ctx -> manageReload(ctx, api))
                )
                .then(Commands.argument("gui", StringArgumentType.word())
                        .requires(src -> src.getExecutor() instanceof Player)
                        .executes(ctx -> manageGui(ctx, api))
                );
    }
    private static int manageReload(CommandContext<CommandSourceStack> ctx, UUI api)
    {
        api.getPlugin().load();
        ctx.getSource().getSender().sendMessage("Reloaded!");
        return Command.SINGLE_SUCCESS;
    }

    private static int manageGui(CommandContext<CommandSourceStack> ctx, UUI api)
    {
        if (!(ctx.getSource().getSender() instanceof Player player))
            return Command.SINGLE_SUCCESS;

        String guiName = ctx.getArgument("gui", String.class);

        @Nullable Gui gui = api.getGuiManager().instantiateGui(guiName);

        if (gui == null || gui.getPermission() != null && !player.hasPermission(gui.getPermission()))
        {
            player.sendMessage("Invalid / bad gui or no permission!");
            return Command.SINGLE_SUCCESS;
        }

        api.getContextManager().add(api.getGuiManager().openGui(gui, player));
        player.sendMessage("Opening gui...");

        return Command.SINGLE_SUCCESS;
    }
}
