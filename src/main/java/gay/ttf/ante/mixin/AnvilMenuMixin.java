package gay.ttf.ante.mixin;

import net.minecraft.world.inventory.AnvilMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

/**
 * Server-side: remove the 40-level "too expensive" hard cap in createResult.
 * Keeps XP cost; only removes the absolute block above 39/40.
 */
@Mixin(AnvilMenu.class)
public class AnvilMenuMixin {
	// WHY HAVE MOJANG DEVS HARDCODED THE CONSTANTS??
	@ModifyConstant(method = "createResultInternal", constant = @Constant(intValue = 40))
	private int raiseTooExpensiveCap(int original) {
		return Integer.MAX_VALUE;
	}
	@ModifyConstant(method = "createResultInternal", constant = @Constant(intValue = 39))
	private int raiseMaxDisplayedCost(int original) {
		return Integer.MAX_VALUE - 1;
	}
}
