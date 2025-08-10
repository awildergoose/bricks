package bricks;

import bricks.renderer.BrickModel;
import bricks.renderer.BrickRenderer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.util.Identifier;

import static bricks.Bricks.MOD_ID;

public class BricksClient implements ClientModInitializer {
	public static final EntityModelLayer MODEL_BRICK_LAYER = new EntityModelLayer(Identifier.of(MOD_ID, "brick"), "main");

	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(Bricks.BRICK_ENTITY, BrickRenderer::new);
		EntityModelLayerRegistry.registerModelLayer(MODEL_BRICK_LAYER, BrickModel::getTexturedModelData);
	}
}