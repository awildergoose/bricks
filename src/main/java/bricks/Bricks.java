package bricks;

import bricks.entity.BrickEntity;
import net.fabricmc.api.ModInitializer;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.dispenser.ItemDispenserBehavior;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnReason;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPointer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public class Bricks implements ModInitializer {
	public static final String MOD_ID = "bricks";

	public static final EntityType<BrickEntity> BRICK_ENTITY = Registry.register(
			Registries.ENTITY_TYPE,
			Identifier.of(MOD_ID, "brick"),
			EntityType.Builder.create(BrickEntity::new, SpawnGroup.MISC)
					.dimensions(0.25F, 0.25F)
					.maxTrackingRange(4)
					.trackingTickInterval(10)
					.build(RegistryKey.of(
							Registries.ENTITY_TYPE.getKey(),
							Identifier.of(MOD_ID, "brick"
							)))
	);

	@Override
	public void onInitialize() {
		DispenserBlock.registerBehavior(Items.BRICK, new ItemDispenserBehavior() {
			@Override
			public ItemStack dispenseSilently(BlockPointer pointer, ItemStack stack) {
				Direction direction = pointer.state().get(DispenserBlock.FACING);
				BlockPos blockPos = pointer.pos().offset(direction);
				ServerWorld serverWorld = pointer.world();
				BrickEntity entity = Bricks.BRICK_ENTITY.spawn(serverWorld, blockPos, SpawnReason.DISPENSER);

				if (entity != null) {

					entity.setPosition(entity.getPos().offset(Direction.UP, 0.5));
					entity.setVelocity(direction.getDoubleVector().multiply(BrickEntity.SPEED));
					stack.decrement(1);
				}

				return stack;
			}
		});
	}
}