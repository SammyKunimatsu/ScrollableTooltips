package club.sk1er.mods.scrollabletooltips;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.screens.inventory.tooltip.ClientTooltipComponent;
import net.minecraftforge.client.event.RegisterGuiOverlaysEvent;
import net.minecraftforge.client.event.RenderTooltipEvent;
import net.minecraftforge.client.gui.overlay.IGuiOverlay;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.List;

public class TooltipRenderer {
    private List<ClientTooltipComponent> tooltip;
    private int tooltipX;
    private int tooltipY;

    @SubscribeEvent
    public void onTooltip(RenderTooltipEvent.Pre event) {
        this.tooltip = event.getComponents();
        this.tooltipX = event.getX();
        this.tooltipY = event.getY();
        event.setCanceled(true);
    }

    @SubscribeEvent
    public void registerOverlay(RegisterGuiOverlaysEvent event) {
        event.registerAboveAll("scrollable_tooltips", (gui, poseStack, partialTicks, screenWidth, screenHeight) -> {
            if (tooltip != null) {
                int tooltipHeight = 0;
                for (ClientTooltipComponent component : tooltip) {
                    tooltipHeight += component.getHeight();
                }

                poseStack.pushPose();
                GuiUtilsOverride.drawHoveringText(poseStack, null, screenHeight, tooltipY, tooltipHeight);
                gui.renderTooltip(poseStack, tooltip, tooltipX, tooltipY);
                poseStack.popPose();

                tooltip = null;
            }
        });
    }
}
