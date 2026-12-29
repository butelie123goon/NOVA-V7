package nova;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;

public class NovaTitle extends Screen {
    public NovaTitle() { super(Component.literal("Nova Client")); }

    private void add(int row, String name, Runnable action) {
        addRenderableWidget(Button.builder(Component.literal(name), b -> action.run())
            .bounds(30, height / 2 - 30 + row * 24, 150, 20).build());
    }

    @Override
    protected void init() {
        add(0, "SINGLEPLAYER", () -> minecraft.setScreen(new SelectWorldScreen(this)));
        add(1, "MULTIPLAYER", () -> minecraft.setScreen(new JoinMultiplayerScreen(this)));
        add(2, "OPTIONS", () -> minecraft.setScreen(new OptionsScreen(this, minecraft.options)));
        add(3, "QUIT GAME", minecraft::stop);
    }

    @Override
    public void render(GuiGraphics g, int mx, int my, float delta) {
        Theme.background(g, width, height);
        g.pose().pushMatrix();
        g.pose().translate(30, height / 2f - 88);
        g.pose().scale(4, 4);
        g.drawString(font, "NOVA", 0, 0, 0xFFFFFFFF);
        g.pose().popMatrix();
        g.drawString(font, "-----  C L I E N T  -----", 32, height / 2 - 48, 0xFFFF7FD8);
        g.drawString(font, "Made by @sebiiinbb", 8, height - 14, 0xFFD8B8FF);
        // floating crystal
        int cx = width * 3 / 4, cy = height / 2 + (int) (6 * Math.sin(System.currentTimeMillis() / 600.0));
        for (int i = -60; i <= 60; i++) {
            int half = (60 - Math.abs(i)) * 2 / 3;
            g.fill(cx - half, cy + i, cx, cy + i + 1, 0xE0FF5FD2);
            g.fill(cx, cy + i, cx + half, cy + i + 1, 0xE08B3DFF);
        }
        super.render(g, mx, my, delta);
    }

    @Override
    public boolean shouldCloseOnEsc() { return false; }
}
