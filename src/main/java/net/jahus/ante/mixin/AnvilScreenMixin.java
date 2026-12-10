package net.jahus.ante.mixin;

import net.minecraft.client.gui.screens.inventory.AnvilScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * Client-side: stop showing "Too Expensive!" when cost >= 40.
 * In 26.x, label drawing moved from renderLabels(GuiGraphics, ...) to
 * extractLabels(GuiGraphicsExtractor, ...).
 */
@Mixin(AnvilScreen.class)
public class AnvilScreenMixin {
	@ModifyConstant(method = "extractLabels", constant = @Constant(intValue = 40))
	private int raiseTooExpensiveLabel(int original) {
		return Integer.MAX_VALUE;
	}
}
