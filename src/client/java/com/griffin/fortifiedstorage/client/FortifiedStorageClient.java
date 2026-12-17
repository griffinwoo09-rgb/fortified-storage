package com.griffin.fortifiedstorage.client;

import com.griffin.fortifiedstorage.FortifiedStorage;
import com.griffin.fortifiedstorage.ModContent;
import com.griffin.fortifiedstorage.client.render.FortifiedChestRenderer;
import com.griffin.fortifiedstorage.client.render.FortifiedShulkerBoxRenderer;
import com.griffin.fortifiedstorage.client.screen.FortifiedContainerScreen;
import com.griffin.fortifiedstorage.client.texture.TieredSpriteSource;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.SpriteSourceRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public final class FortifiedStorageClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		FortifiedConfig.load();
		SpriteSourceRegistry.register(FortifiedStorage.id("tiered"), TieredSpriteSource.CODEC);
		blockEntityRenderer(ModContent.CHEST_BLOCK_ENTITY, FortifiedChestRenderer::new);
		blockEntityRenderer(ModContent.SHULKER_BOX_BLOCK_ENTITY, FortifiedShulkerBoxRenderer::new);
		menuScreen(ModContent.MENU, FortifiedContainerScreen::new);
	}

	// 26.4 moved block entity renderers and menu screens into client registries keyed by the type's id.
	private static <T extends BlockEntity, S extends BlockEntityRenderState> void blockEntityRenderer(BlockEntityType<? extends T> type, BlockEntityRendererProvider<T, S> provider) {
		Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER,
			ResourceKey.create(ClientRegistries.BLOCK_ENTITY_RENDERER, BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type)), provider);
	}

	private static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void menuScreen(MenuType<? extends M> type, MenuScreens.ScreenConstructor<M, U> constructor) {
		Registry.register(BuiltInClientRegistries.MENU_SCREEN,
			ResourceKey.create(ClientRegistries.MENU_SCREEN, BuiltInRegistries.MENU.getKey(type)), constructor);
	}
}
