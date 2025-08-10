package bricks.mixin;

import bricks.entity.BrickEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Item.class)
public class BrickItemMixin {
	@Unique
	private static final float SPEED = 1f;

	@SuppressWarnings("UnresolvedMixinReference")
	@Inject(at = @At("HEAD"), method = "use", cancellable = true)
	private void use(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<ActionResult> info) {
		ItemStack itemStack = user.getStackInHand(hand);
		if (itemStack.getItem() != Items.BRICK) return;
		world.playSound(null, user.getX(), user.getY(), user.getZ(), SoundEvents.ENTITY_ARROW_HIT_PLAYER, SoundCategory.NEUTRAL, 0.5F, 1F);

		if (!world.isClient) {
			BrickEntity brickEntity = BrickEntity.create(user, world, itemStack);
			brickEntity.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, SPEED, 0F);
			world.spawnEntity(brickEntity);
		}

		user.incrementStat(Stats.USED.getOrCreateStat(itemStack.getItem()));

		if (!user.getAbilities().creativeMode)
			itemStack.decrement(1);

		info.setReturnValue(ActionResult.SUCCESS);
		info.cancel();
	}
}