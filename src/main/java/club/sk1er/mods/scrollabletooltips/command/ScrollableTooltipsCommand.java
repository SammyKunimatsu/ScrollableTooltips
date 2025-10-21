package club.sk1er.mods.scrollabletooltips.command;

import club.sk1er.mods.scrollabletooltips.Config;
import club.sk1er.mods.scrollabletooltips.ScrollableTooltips;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;

public class ScrollableTooltipsCommand {
    public ScrollableTooltipsCommand(CommandDispatcher<CommandSourceStack> dispatcher) {
        LiteralArgumentBuilder<CommandSourceStack> command = Commands.literal("scrollabletooltips")
                .executes(context -> {
                    ScrollableTooltips.displayScreen = new Config().gui();
                    return 1;
                });
        dispatcher.register(command);
    }
}
