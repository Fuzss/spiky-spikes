package fuzs.spikyspikes.neoforge.client;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.neoforge.api.data.v3.core.DataProviderBuilder;
import fuzs.spikyspikes.common.SpikySpikes;
import fuzs.spikyspikes.common.client.SpikySpikesClient;
import fuzs.spikyspikes.common.client.renderer.block.model.SpikeModelGenerator;
import fuzs.spikyspikes.common.data.client.ModLanguageProvider;
import fuzs.spikyspikes.common.data.client.ModModelProvider;
import fuzs.spikyspikes.common.util.DestroyEffectsHelper;
import fuzs.spikyspikes.common.world.level.block.SpikeBlock;
import net.minecraft.client.particle.ParticleEngine;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.geometry.UnbakedGeometry;
import net.minecraft.client.resources.model.sprite.TextureSlots;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.extensions.common.IClientBlockExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.model.DelegateUnbakedModel;
import net.neoforged.neoforge.client.model.UnbakedModelLoader;
import net.neoforged.neoforge.client.registries.NeoForgeClientRegistries;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(value = SpikySpikes.MOD_ID, dist = Dist.CLIENT)
public class SpikySpikesNeoForgeClient {

    private static final DeferredRegister<UnbakedModelLoader<?>> UNBAKED_MODEL_LOADERS = DeferredRegister.create(
            NeoForgeClientRegistries.Keys.UNBAKED_MODEL_LOADER,
            SpikySpikes.MOD_ID);

    public SpikySpikesNeoForgeClient(ModContainer modContainer) {
        ClientModConstructor.construct(SpikySpikes.MOD_ID, SpikySpikesClient::new);
        registerLoadingHandlers(modContainer.getEventBus());
        DataProviderBuilder.of(SpikySpikes.MOD_ID).addProvider(ModLanguageProvider::new, ModModelProvider::new);
    }

    private static void registerLoadingHandlers(IEventBus eventBus) {
        UNBAKED_MODEL_LOADERS.register(eventBus);
        UNBAKED_MODEL_LOADERS.register("builtin/spike",
                () -> (JsonObject jsonObject, JsonDeserializationContext context) -> {
                    // https://docs.neoforged.net/docs/resources/client/models/modelloaders/#reusing-the-default-model-loader
                    jsonObject.remove("loader");
                    return new DelegateUnbakedModel(context.deserialize(jsonObject, UnbakedModel.class)) {
                        @Override
                        public TextureSlots.Data textureSlots() {
                            return SpikeModelGenerator.TEXTURE_SLOTS;
                        }

                        @Override
                        public UnbakedGeometry geometry() {
                            return SpikeModelGenerator::bake;
                        }
                    };
                });
        eventBus.addListener((final RegisterClientExtensionsEvent event) -> {
            for (Block block : BuiltInRegistries.BLOCK) {
                if (block instanceof SpikeBlock) {
                    event.registerBlock(new IClientBlockExtensions() {
                        @Override
                        public boolean addDestroyEffects(BlockState blockState, Level level, BlockPos blockPos, ParticleEngine particleEngine) {
                            return DestroyEffectsHelper.addDestroyEffects(blockState, level, blockPos, particleEngine)
                                    || IClientBlockExtensions.super.addDestroyEffects(blockState,
                                    level,
                                    blockPos,
                                    particleEngine);
                        }
                    }, block);
                }
            }
        });
    }
}
