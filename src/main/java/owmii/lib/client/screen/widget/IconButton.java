package owmii.lib.client.screen.widget;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import owmii.lib.client.screen.Texture;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class IconButton extends Button {
    protected final Minecraft mc = Minecraft.getInstance();
    private Consumer<List<Component>> tooltipConsumer = tooltip -> {
    };
    private Screen screen;
    private Texture texture;
    private Texture hovering;
    private ItemStack stack;
    private float xOffset;
    private float yOffset;

    @Nullable
    private SoundEvent sound;

    public IconButton(int x, int y, Component text, Texture texture, OnPress onPress, Screen screen) {
        this(x, y, ItemStack.EMPTY, texture, Texture.EMPTY, text, onPress, screen);
    }

    public IconButton(int x, int y, Component text, Texture texture, OnPress onPress, Texture hovering, Screen screen) {
        this(x, y, ItemStack.EMPTY, texture, hovering, text, onPress, screen);
    }

    public IconButton(int x, int y, Texture texture, OnPress onPress, Screen screen) {
        this(x, y, ItemStack.EMPTY, texture, Texture.EMPTY, Component.empty(), onPress, screen);
    }

    public IconButton(int x, int y, Texture texture, Texture hovering, OnPress onPress, Screen screen) {
        this(x, y, ItemStack.EMPTY, texture, hovering, Component.empty(), onPress, screen);
    }

    public IconButton(int x, int y, ItemStack stack, Texture texture, OnPress onPress, Screen screen) {
        this(x, y, stack, texture, Texture.EMPTY, Component.empty(), onPress, screen);
    }

    public IconButton(int x, int y, ItemStack stack, Texture texture, Texture hovering, OnPress onPress, Screen screen) {
        this(x, y, stack, texture, hovering, Component.empty(), onPress, screen);
    }

    public IconButton(int x, int y, ItemStack stack, Texture texture, Texture hovering, Component text, OnPress onPress, Screen screen) {
        super(Button.builder(text, onPress).bounds(x, y, texture.getWidth(), texture.getHeight()));
        this.texture = texture;
        this.screen = screen;
        this.hovering = hovering;
        this.stack = stack;
    }

    @Override
    protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        if (isHoveredOrFocused() && !this.hovering.isEmpty()) {
            this.hovering.draw(guiGraphics, getX(), getY());
        } else {
            this.texture.draw(guiGraphics, getX(), getY());
        }
        String s = getMessage().getString();
        if (!s.isEmpty()) {
            int width = this.mc.font.width(s);
            guiGraphics.drawString(this.mc.font, s, (int) (this.xOffset + getX() + 0.5F + this.width / 2.0F - width / 2.0F), (int) (this.yOffset + getY() + this.height / 2.0F - 4), 0x555555, false);
        }
        if (!this.stack.isEmpty()) {
            guiGraphics.pose().pushPose();
            guiGraphics.pose().translate(this.xOffset + getX() - 8.0D + this.width / 2.0F, this.yOffset + getY() - 8.0D + this.height / 2.0F, 0.0D);
            guiGraphics.renderItem(this.stack, 0, 0);
            guiGraphics.pose().popPose();
        }
    }

    public void renderToolTip(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        List<Component> tooltip = new ArrayList<>();
        this.tooltipConsumer.accept(tooltip);
        if (!tooltip.isEmpty()) {
            guiGraphics.renderComponentTooltip(this.mc.font, tooltip, mouseX, mouseY);
        }
    }

    public Screen getScreen() {
        return this.screen;
    }

    public IconButton setScreen(Screen screen) {
        this.screen = screen;
        return this;
    }

    public Texture getTexture() {
        return this.texture;
    }

    public IconButton setTexture(Texture texture) {
        this.texture = texture;
        return this;
    }

    public Texture getHovering() {
        return this.hovering;
    }

    public IconButton setHovering(Texture hovering) {
        this.hovering = hovering;
        return this;
    }

    public Consumer<List<Component>> getTooltipConsumer() {
        return this.tooltipConsumer;
    }

    public IconButton setTooltip(Consumer<List<Component>> tooltipConsumer) {
        this.tooltipConsumer = tooltipConsumer;
        return this;
    }

    public IconButton setStackInSlot(ItemStack stack) {
        this.stack = stack;
        return this;
    }

    public IconButton xOffset(float xOffset) {
        this.xOffset = xOffset;
        return this;
    }

    public IconButton yOffset(float yOffset) {
        this.yOffset = yOffset;
        return this;
    }

    @Override
    public void playDownSound(net.minecraft.client.sounds.SoundManager handler) {
        if (this.sound != null) {
            handler.play(SimpleSoundInstance.forUI(this.sound, 1.0F));
        }
    }

    public IconButton setClickSound() {
        this.sound = SoundEvents.UI_BUTTON_CLICK.get();
        return this;
    }

    public IconButton setSound(@Nullable SoundEvent sound) {
        this.sound = sound;
        return this;
    }
}
