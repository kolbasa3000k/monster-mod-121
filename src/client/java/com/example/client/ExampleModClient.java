package com.example.client;

import com.example.ExampleMod;
import com.example.MisterSlozhno;
import com.mojang.blaze3d.vertex.PoseStack;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.renderer.entity.ZombieRenderer;
import net.minecraft.client.renderer.entity.state.ZombieRenderState;
import net.minecraft.resources.Identifier;

public class ExampleModClient implements ClientModInitializer {
	private static final Identifier MISTER_TEXTURE =
Identifier.withDefaultNamespace("textures/entity/zombie/zombie.png");

	@Override
	public void onInitializeClient() {
		EntityRendererRegistry.register(ExampleMod.MISTER_SLOZHNO, context -> new ZombieRenderer(context) {
			@Override
			public Identifier getTextureLocation(ZombieRenderState state) {
				return MISTER_TEXTURE;
			}

			@Override
			protected void scale(ZombieRenderState state, PoseStack poseStack) {
				poseStack.scale(0.82f, 1.42f, 0.82f);
			}
		});
	}
}