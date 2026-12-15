package fuzs.spikyspikes.common.data.tags;

import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import fuzs.spikyspikes.common.init.ModRegistry;
import fuzs.spikyspikes.common.init.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

public class ModItemTagProvider extends AbstractTagsProvider<Item> {

    public ModItemTagProvider(DataProviderContext context) {
        super(Registries.ITEM, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ModTags.Items.SPIKES_ITEM_TAG)
                .add(ModRegistry.WOODEN_SPIKE_ITEM,
                        ModRegistry.STONE_SPIKE_ITEM,
                        ModRegistry.IRON_SPIKE_ITEM,
                        ModRegistry.GOLDEN_SPIKE_ITEM)
                .addTag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG);
        this.tag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG)
                .add(ModRegistry.DIAMOND_SPIKE_ITEM, ModRegistry.NETHERITE_SPIKE_ITEM);
        this.tag(ItemTags.SHARP_WEAPON_ENCHANTABLE).addTag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG);
        this.tag(ItemTags.WEAPON_ENCHANTABLE).addTag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG);
        this.tag(ItemTags.MELEE_WEAPON_ENCHANTABLE).addTag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG);
        this.tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).addTag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG);
        this.tag(ItemTags.SWEEPING_ENCHANTABLE).addTag(ModTags.Items.ENCHANTABLE_SPIKES_ITEM_TAG);
    }
}
