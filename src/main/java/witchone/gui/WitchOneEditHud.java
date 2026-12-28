package witchone.gui;

import java.io.IOException;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import witchone.hud.HudElement;
import witchone.core.WitchOneClient;

public final class WitchOneEditHud extends GuiScreen {
    private HudElement dragging;
    private int dragOffsetX, dragOffsetY;

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        for (HudElement element : WitchOneClient.getHud().elements()) {
            int fill = element.background ? 0xAA1A1026 : 0x00000000;
            if (element.background) Gui.drawRect(element.x, element.y, element.x + element.width,
                    element.y + element.height, fill);
            Gui.drawRect(element.x, element.y, element.x + element.width,
                    element.y + 1, 0xFFFF70F2);
            this.fontRendererObj.drawStringWithShadow(element.title + (element.background ? " [BG]" : " [NO BG]"),
                    element.x + 5, element.y + 5, 0xFFFFFFFF);
        }
        this.drawCenteredString(this.fontRendererObj, "DRAG: MOVE    RIGHT CLICK: BACKGROUND ON/OFF    ESC: SAVE",
                this.width / 2, this.height - 18, 0xFFD5A5FF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        HudElement[] elements = WitchOneClient.getHud().elements();
        for (int i = elements.length - 1; i >= 0; i--) {
            HudElement element = elements[i];
            if (mouseX >= element.x && mouseX <= element.x + element.width
                    && mouseY >= element.y && mouseY <= element.y + element.height) {
                if (mouseButton == 1) {
                    element.background = !element.background;
                    WitchOneClient.save();
                    return;
                }
                if (mouseButton == 0) {
                    dragging = element;
                    dragOffsetX = mouseX - element.x;
                    dragOffsetY = mouseY - element.y;
                    return;
                }
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void mouseClickMove(int mouseX, int mouseY, int clickedMouseButton, long timeSinceLastClick) {
        if (dragging != null && clickedMouseButton == 0) {
            dragging.x = Math.max(0, Math.min(this.width - dragging.width, mouseX - dragOffsetX));
            dragging.y = Math.max(0, Math.min(this.height - dragging.height, mouseY - dragOffsetY));
        }
        super.mouseClickMove(mouseX, mouseY, clickedMouseButton, timeSinceLastClick);
    }

    @Override
    protected void mouseReleased(int mouseX, int mouseY, int state) {
        dragging = null;
        WitchOneClient.save();
        super.mouseReleased(mouseX, mouseY, state);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1 || keyCode == 184) {
            WitchOneClient.save();
            this.mc.displayGuiScreen(null);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }
}
