package club.sk1er.mods.scrollabletooltips;

import club.sk1er.mods.scrollabletooltips.command.ScrollableTooltipsCommand;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.commands.CommandSourceStack;
import net.minecraftforge.client.event.RegisterClientCommandsEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(ScrollableTooltips.MOD_ID)
public class ScrollableTooltips {
    public static final String MOD_ID = "scrollable_tooltips";
    public static Screen displayScreen = null;

    public ScrollableTooltips() {
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new TooltipRenderer());
        MinecraftForge.EVENT_BUS.register(new GuiUtilsOverride());
    }

    @SubscribeEvent
    public void onRegisterCommands(RegisterClientCommandsEvent event) {
        CommandDispatcher<CommandSourceStack> dispatcher = event.getDispatcher();
        new ScrollableTooltipsCommand(dispatcher);
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (displayScreen == null) return;
        Minecraft.getInstance().setScreen(displayScreen);
        displayScreen = null;
    }
}
