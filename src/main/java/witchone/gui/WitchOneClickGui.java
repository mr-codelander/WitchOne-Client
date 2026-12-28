package witchone.gui;

import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiScreen;
import org.lwjgl.input.Mouse;
import witchone.core.ClientModule;
import witchone.core.WitchOneClient;

/** Scrollable module list. Left click toggles a module. */
public final class WitchOneClickGui extends GuiScreen {
    private int scroll;

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        this.drawDefaultBackground();
        int x = this.width / 2 - 180, y = 24, w = 360, bottom = this.height - 28;
        Gui.drawRect(x, y, x + w, bottom, 0xEE10091B);
        Gui.drawRect(x, y, x + w, y + 2, 0xFF9B42D8);
        this.drawCenteredString(this.fontRendererObj, "WITCHONE  |  MODULES", this.width / 2, y + 10, 0xFFE0C8FF);
        int top = y + 32, rowHeight = 24;
        List<ClientModule> modules = WitchOneClient.getModules();
        int visible = Math.max(0, (bottom - top - 20) / rowHeight);
        int maxScroll = Math.max(0, modules.size() - visible);
        scroll = Math.max(0, Math.min(scroll, maxScroll));
        Gui.drawRect(x + 8, top, x + w - 8, bottom - 18, 0x66170D22);
        this.fontRendererObj.drawStringWithShadow("LEFT CLICK: TOGGLE    MOUSE WHEEL: SCROLL", x + 14, bottom - 14, 0xFFB88BDA);
        int oldScissorX = 0;
        net.minecraft.client.gui.ScaledResolution sr = new net.minecraft.client.gui.ScaledResolution(mc);
        int scale = sr.getScaleFactor();
        org.lwjgl.opengl.GL11.glEnable(org.lwjgl.opengl.GL11.GL_SCISSOR_TEST);
        org.lwjgl.opengl.GL11.glScissor((x + 8) * scale, (this.height - (bottom - 18)) * scale,
                (w - 16) * scale, (bottom - 18 - top) * scale);
        for (int i = scroll; i < modules.size() && i < scroll + visible + 1; i++) {
            ClientModule module = modules.get(i);
            int rowY = top + (i - scroll) * rowHeight;
            int color = !module.isImplemented() ? 0xFF888888 : (module.isEnabled() ? 0xFFD59BFF : 0xFFEEEEEE);
            Gui.drawRect(x + 12, rowY, x + w - 12, rowY + 21,
                    module.isEnabled() ? 0xAA4B176F : 0x8830203A);
            String state = !module.isImplemented() ? "PLANNED" : (module.isEnabled() ? "ON" : "OFF");
            this.fontRendererObj.drawStringWithShadow(module.getName(), x + 22, rowY + 6, color);
            this.fontRendererObj.drawStringWithShadow(state, x + w - 78, rowY + 6, color);
        }
        org.lwjgl.opengl.GL11.glDisable(org.lwjgl.opengl.GL11.GL_SCISSOR_TEST);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public void handleMouseInput() throws IOException {
        super.handleMouseInput();
        int wheel = Mouse.getEventDWheel();
        if (wheel != 0) scroll = Math.max(0, scroll + (wheel > 0 ? -1 : 1));
    }

    @Override
    protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
        if (mouseButton == 0) {
            int x = this.width / 2 - 180, top = 24 + 32, bottom = this.height - 28 - 18;
            int rowHeight = 24;
            int visible = Math.max(0, (bottom - top) / rowHeight);
            int index = scroll + (mouseY - top) / rowHeight;
            if (mouseX >= x + 12 && mouseX <= x + 348 && mouseY >= top && mouseY < bottom
                    && index >= scroll && index < WitchOneClient.getModules().size() && index < scroll + visible + 1) {
                ClientModule module = WitchOneClient.getModules().get(index);
                if (module.isImplemented()) {
                    module.toggle();
                    WitchOneClient.save();
                }
                return;
            }
        }
        super.mouseClicked(mouseX, mouseY, mouseButton);
    }

    @Override
    protected void keyTyped(char typedChar, int keyCode) throws IOException {
        if (keyCode == 1 || keyCode == 54) {
            this.mc.displayGuiScreen(null);
            return;
        }
        super.keyTyped(typedChar, keyCode);
    }
}
