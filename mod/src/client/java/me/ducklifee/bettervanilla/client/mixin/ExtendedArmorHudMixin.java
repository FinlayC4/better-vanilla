package me.ducklifee.bettervanilla.client.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public class ExtendedArmorHudMixin {

    private static final int ROWS_TO_SHOW = 3;

    // These constants should only be changed if Minecraft's armor HUD rendering changes
    private static final int SPRITES_PER_ROW = 10;
    private static final int SPRITE_SIZE = 9;
    private static final int SPRITE_SPACING_X = 8;
    private static final int ARMOR_PER_ROW = SPRITES_PER_ROW * 2; // each icon = 2 armor points
    private static final int ROW_HEIGHT = 10;

    // Shadow the sprite references from Hud so we can use them in our custom method
    @Shadow private static Identifier ARMOR_FULL_SPRITE;
    @Shadow private static Identifier ARMOR_HALF_SPRITE;
    @Shadow private static Identifier ARMOR_EMPTY_SPRITE;

    @Inject(method = "extractArmor", at = @At("HEAD"), cancellable = true)
    private static void onExtractArmor(
        GuiGraphicsExtractor graphics,
        Player player,
        int yLineBase,
        int numHealthRows,
        int healthRowHeight,
        int xLeft,
        CallbackInfo ci
    ) {
        ci.cancel(); // Cancel vanilla's armor renderer

        int armor = player.getArmorValue();
        if (armor <= 0) return; // Don't show armor graphics if player has no armor points

        // First armor row should start above topmost health row
        int baseY = yLineBase - (numHealthRows - 1) * healthRowHeight - ROW_HEIGHT;

        for (int row = 0; row < ROWS_TO_SHOW; row++) {
            int rowArmor = armor - row * ARMOR_PER_ROW;
            
            renderArmorRow(graphics, xLeft, baseY - row * ROW_HEIGHT, rowArmor);
        }
    }

    private static void renderArmorRow(
        GuiGraphicsExtractor graphics,
        int xLeft,
        int yLineArmor,
        int rowArmor
    ) {
        for (int i = 0; i < SPRITES_PER_ROW; ++i) {
            graphics.blitSprite(
                RenderPipelines.GUI_TEXTURED,
                resolveArmorSprite(i, rowArmor),
                xLeft + i * SPRITE_SPACING_X, // Sprite X position
                yLineArmor, // Sprite Y position
                SPRITE_SIZE, // Sprite width
                SPRITE_SIZE // Sprite height
            );
        }
    }

    /** Resolves the armor sprite based on its position and the row's armor value. */
    private static Identifier resolveArmorSprite(int spriteIndex, int rowArmor) {
        if (spriteIndex * 2 + 1 < rowArmor) {
            return ARMOR_FULL_SPRITE;
        }
        if (spriteIndex * 2 + 1 == rowArmor) {
            return ARMOR_HALF_SPRITE;
        }
        return ARMOR_EMPTY_SPRITE;
    }
}