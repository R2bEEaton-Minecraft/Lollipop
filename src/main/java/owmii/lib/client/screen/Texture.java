package owmii.lib.client.screen;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class Texture {
    public static final Texture EMPTY = new Texture(new ResourceLocation("minecraft", "textures/misc/unknown_pack.png"), 0, 0, 0, 0);

    private final ResourceLocation location;
    private final int width;
    private final int height;
    private final int u;
    private final int v;
    private final int tw;
    private final int th;

    public Texture(ResourceLocation location, int width, int height) {
        this(location, width, height, 0, 0, width, height);
    }

    public Texture(ResourceLocation location, int width, int height, int u, int v) {
        this(location, width, height, u, v, 256, 256);
    }

    public Texture(ResourceLocation location, int width, int height, int u, int v, int dim) {
        this(location, width, height, u, v, dim, dim);
    }

    public Texture(ResourceLocation location, int width, int height, int u, int v, int tw, int th) {
        this.location = location;
        this.width = width;
        this.height = height;
        this.u = u;
        this.v = v;
        this.tw = tw;
        this.th = th;
    }

    public void drawScalableW(GuiGraphics guiGraphics, float size, int x, int y) {
        scaleW((int) (size * this.width)).draw(guiGraphics, x, y);
    }

    public void drawScalableH(GuiGraphics guiGraphics, float size, int x, int y) {
        int scaled = (int) (size * this.height);
        scaleH(scaled).moveV(this.height - scaled).draw(guiGraphics, x, y + this.height - scaled);
    }

    public void draw(GuiGraphics guiGraphics, int x, int y) {
        if (!isEmpty()) {
            guiGraphics.blit(this.location, x, y, this.u, this.v, this.width, this.height, this.tw, this.th);
        }
    }

    public Texture addW(int width) {
        return scaleW(this.width + width);
    }

    public Texture addH(int height) {
        return scaleH(this.height + height);
    }

    public Texture remW(int width) {
        return scaleW(this.width - width);
    }

    public Texture remH(int height) {
        return scaleH(this.height - height);
    }

    public Texture scaleW(int width) {
        return scale(width, this.height);
    }

    public Texture scaleH(int height) {
        return scale(this.width, height);
    }

    public Texture scale(int width, int height) {
        return new Texture(this.location, width, height, this.u, this.v, this.tw, this.th);
    }

    public Texture moveU(int u) {
        return move(u, 0);
    }

    public Texture moveV(int v) {
        return move(0, v);
    }

    public Texture move(int u, int v) {
        return new Texture(this.location, this.width, this.height, this.u + u, this.v + v, this.tw, this.th);
    }

    public ResourceLocation getLocation() {
        return this.location;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public int getU() {
        return this.u;
    }

    public int getV() {
        return this.v;
    }

    public boolean isEmpty() {
        return this.width == 0 || this.height == 0;
    }

    public boolean isMouseOver(int x, int y, double mouseX, double mouseY) {
        return mouseX >= x && mouseY >= y && mouseX < x + this.width && mouseY < y + this.height;
    }
}
