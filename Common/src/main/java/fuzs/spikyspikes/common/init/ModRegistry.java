package fuzs.spikyspikes.common.init;

import fuzs.puzzleslib.common.api.init.v4.ContentRegistrationHelper;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import fuzs.spikyspikes.common.SpikySpikes;
import fuzs.spikyspikes.common.world.item.SpikeItem;
import fuzs.spikyspikes.common.world.level.block.SpikeBlock;
import fuzs.spikyspikes.common.world.level.block.SpikeMaterial;
import fuzs.spikyspikes.common.world.level.block.entity.SpikeBlockEntity;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(SpikySpikes.MOD_ID);
    public static final Holder.Reference<Block> WOODEN_SPIKE_BLOCK = REGISTRIES.whenOnFabricLike()
            .registerBlock("wooden_spike",
                    (BlockBehaviour.Properties properties) -> new SpikeBlock(SpikeMaterial.WOOD, properties),
                    ModRegistry::woodenSpikeProperties);
    public static final Holder.Reference<Block> STONE_SPIKE_BLOCK = REGISTRIES.whenOnFabricLike()
            .registerBlock("stone_spike",
                    (BlockBehaviour.Properties properties) -> new SpikeBlock(SpikeMaterial.STONE, properties),
                    ModRegistry::stoneSpikeProperties);
    public static final Holder.Reference<Block> IRON_SPIKE_BLOCK = REGISTRIES.whenOnFabricLike()
            .registerBlock("iron_spike",
                    (BlockBehaviour.Properties properties) -> new SpikeBlock(SpikeMaterial.IRON, properties),
                    ModRegistry::ironSpikeProperties);
    public static final Holder.Reference<Block> GOLDEN_SPIKE_BLOCK = REGISTRIES.whenOnFabricLike()
            .registerBlock("golden_spike",
                    (BlockBehaviour.Properties properties) -> new SpikeBlock(SpikeMaterial.GOLD, properties),
                    ModRegistry::goldenSpikeProperties);
    public static final Holder.Reference<Block> DIAMOND_SPIKE_BLOCK = REGISTRIES.whenOnFabricLike()
            .registerBlock("diamond_spike",
                    (BlockBehaviour.Properties properties) -> new SpikeBlock(SpikeMaterial.DIAMOND, properties),
                    ModRegistry::diamondSpikeProperties);
    public static final Holder.Reference<Block> NETHERITE_SPIKE_BLOCK = REGISTRIES.whenOnFabricLike()
            .registerBlock("netherite_spike",
                    (BlockBehaviour.Properties properties) -> new SpikeBlock(SpikeMaterial.NETHERITE, properties),
                    ModRegistry::netheriteSpikeProperties);
    public static final Holder.Reference<Item> WOODEN_SPIKE_ITEM = REGISTRIES.registerBlockItem(WOODEN_SPIKE_BLOCK,
            SpikeItem::new,
            () -> new Item.Properties().cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
    public static final Holder.Reference<Item> STONE_SPIKE_ITEM = REGISTRIES.registerBlockItem(STONE_SPIKE_BLOCK,
            SpikeItem::new,
            Item.Properties::new);
    public static final Holder.Reference<Item> IRON_SPIKE_ITEM = REGISTRIES.registerBlockItem(IRON_SPIKE_BLOCK,
            SpikeItem::new,
            Item.Properties::new);
    public static final Holder.Reference<Item> GOLDEN_SPIKE_ITEM = REGISTRIES.registerBlockItem(GOLDEN_SPIKE_BLOCK,
            SpikeItem::new,
            Item.Properties::new);
    public static final Holder.Reference<Item> DIAMOND_SPIKE_ITEM = REGISTRIES.registerBlockItem(DIAMOND_SPIKE_BLOCK,
            SpikeItem::new,
            () -> new Item.Properties().component(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY)
                    .enchantable(1));
    public static final Holder.Reference<Item> NETHERITE_SPIKE_ITEM = REGISTRIES.registerBlockItem(NETHERITE_SPIKE_BLOCK,
            SpikeItem::new,
            () -> new Item.Properties().component(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY)
                    .enchantable(1));
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            DIAMOND_SPIKE_ITEM);
    public static final Holder.Reference<BlockEntityType<SpikeBlockEntity>> SPIKE_BLOCK_ENTITY_TYPE = REGISTRIES.registerBlockEntityType(
            "spike",
            SpikeBlockEntity::new,
            () -> Set.of(WOODEN_SPIKE_BLOCK.value(),
                    STONE_SPIKE_BLOCK.value(),
                    IRON_SPIKE_BLOCK.value(),
                    GOLDEN_SPIKE_BLOCK.value(),
                    DIAMOND_SPIKE_BLOCK.value(),
                    NETHERITE_SPIKE_BLOCK.value()));
    public static void bootstrap() {
        ContentRegistrationHelper.registerTransmuteRecipeSerializers(REGISTRIES);
    }

    public static BlockBehaviour.Properties woodenSpikeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.WOOD)
                .strength(2.0F, 3.0F)
                .sound(BlockSoundSets.WOOD)
                .pushReaction(PushReaction.POPPED);
    }

    public static BlockBehaviour.Properties stoneSpikeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .requiresCorrectToolForDrops()
                .strength(2.0F, 6.0F)
                .pushReaction(PushReaction.POPPED);
    }

    public static BlockBehaviour.Properties ironSpikeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
                .sound(BlockSoundSets.METAL)
                .pushReaction(PushReaction.POPPED);
    }

    public static BlockBehaviour.Properties goldenSpikeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.GOLD)
                .requiresCorrectToolForDrops()
                .strength(3.0F, 6.0F)
                .sound(BlockSoundSets.METAL)
                .pushReaction(PushReaction.POPPED);
    }

    public static BlockBehaviour.Properties diamondSpikeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DIAMOND)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 6.0F)
                .sound(BlockSoundSets.METAL)
                .pushReaction(PushReaction.POPPED);
    }

    public static BlockBehaviour.Properties netheriteSpikeProperties() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.COLOR_BLACK)
                .requiresCorrectToolForDrops()
                .strength(50.0F, 1200.0F)
                .sound(BlockSoundSets.NETHERITE_BLOCK)
                .pushReaction(PushReaction.POPPED);
    }
}
