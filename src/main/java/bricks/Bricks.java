package bricks;

import bricks.entity.BrickEntity;
import net.fabricmc.api.ModInitializer;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;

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
	public void onInitialize() {}
}