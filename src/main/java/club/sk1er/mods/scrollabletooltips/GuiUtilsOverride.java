package club.sk1er.mods.scrollabletooltips;

import com.mojang.blaze3d.vertex.PoseStack;
import gg.essential.universal.UKeyboard;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.List;

public class GuiUtilsOverride {
    public static int scrollY = 0;
    public static boolean allowScrolling;
    public static int scrollX = 0;
    public static double zoomFactor = 1.0;

    public static void drawHoveringText(PoseStack matrixStack, List<String> textLines, int screenHeight, int tooltipY, int tooltipHeight) {
        if (!allowScrolling) {
            scrollX = 0;
            if (tooltipY < 0 && Config.startAtTop) {
                scrollY = -tooltipY + 6;
            } else {
                scrollY = 0;
            }
            zoomFactor = 1.0;
        }

        if (!Config.masterToggle) return;
        allowScrolling = tooltipY < 0;

        matrixStack.translate(scrollX, scrollY, 0);
        matrixStack.scale((float) zoomFactor, (float) zoomFactor, 0);
    }

    @SubscribeEvent
    public void onMouseScroll(InputEvent.MouseScrollingEvent event) {
        if (allowScrolling) {
            double scrollDelta = event.getScrollDelta();
            if (UKeyboard.isCtrlKeyDown() && Config.zoom) {
                zoomFactor *= (1.0 + 0.1 * Integer.signum((int) scrollDelta));
            } else if (UKeyboard.isShiftKeyDown() && Config.horizontalScrolling) {
                if (scrollDelta < 0) {
                    scrollX += 10;
                } else if (scrollDelta > 0) {
                    scrollX -= 10;
                }
            } else if (Config.verticalScrolling) {
                if (scrollDelta < 0) {
                    scrollY -= 10;
                } else if (scrollDelta > 0) {
                    scrollY += 10;
                }
            }
        }
    }
}
