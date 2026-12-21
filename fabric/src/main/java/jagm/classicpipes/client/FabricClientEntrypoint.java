package jagm.classicpipes.client;

import jagm.classicpipes.ClassicPipes;
import jagm.classicpipes.client.renderer.FluidPipeRenderer;
import jagm.classicpipes.client.renderer.PipeRenderer;
import jagm.classicpipes.client.renderer.RecipePipeRenderer;
import jagm.classicpipes.client.screen.*;
import jagm.classicpipes.network.ClientBoundItemListPayload;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.WritableRegistry;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

@SuppressWarnings("unused")
public class FabricClientEntrypoint implements ClientModInitializer {

    // 26.4: renderers and screens are registered in client registries (see Fabric's 26.4 blog post).
    @SuppressWarnings("unchecked")
    private static final WritableRegistry<BlockEntityRendererProvider<?, ?>> BER_REGISTRY = (WritableRegistry<BlockEntityRendererProvider<?, ?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER;
    @SuppressWarnings("unchecked")
    private static final WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> MENU_SCREEN_REGISTRY = (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN;

    @Override
    public void onInitializeClient() {

        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.BASIC_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.GOLDEN_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.COPPER_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.IRON_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.DIAMOND_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.FLINT_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.LAPIS_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.OBSIDIAN_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.BONE_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.ROUTING_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.PROVIDER_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.REQUEST_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.STOCKING_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.MATCHING_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.STORAGE_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.RECIPE_PIPE_ENTITY, RecipePipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.ADVANCED_COPPER_PIPE_ENTITY, PipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.FLUID_PIPE_ENTITY, FluidPipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.COPPER_FLUID_PIPE_ENTITY, FluidPipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.IRON_FLUID_PIPE_ENTITY, FluidPipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.LAPIS_FLUID_PIPE_ENTITY, FluidPipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.DIAMOND_FLUID_PIPE_ENTITY, FluidPipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.OBSIDIAN_FLUID_PIPE_ENTITY, FluidPipeRenderer::new);
        BlockEntityRenderers.register(BER_REGISTRY, ClassicPipes.ADVANCED_COPPER_FLUID_PIPE_ENTITY, FluidPipeRenderer::new);

        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.DIAMOND_PIPE_MENU, DiamondPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.ROUTING_PIPE_MENU, RoutingPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.PROVIDER_PIPE_MENU, ProviderPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.REQUEST_MENU, RequestScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.STOCKING_PIPE_MENU, StockingPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.MATCHING_PIPE_MENU, MatchingPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.STORAGE_PIPE_MENU, StoragePipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.RECIPE_PIPE_MENU, RecipePipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.DIAMOND_FLUID_PIPE_MENU, DiamondFluidPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.ADVANCED_COPPER_PIPE_MENU, AdvancedCopperPipeScreen::new);
        MenuScreens.register(MENU_SCREEN_REGISTRY, ClassicPipes.ADVANCED_COPPER_FLUID_PIPE_MENU, AdvancedCopperFluidPipeScreen::new);

        ClientPlayNetworking.registerGlobalReceiver(ClientBoundItemListPayload.TYPE, (payload, context) -> payload.handle(context.player()));

    }

}
