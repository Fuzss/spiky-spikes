package fuzs.spikyspikes.common.init;

import fuzs.spikyspikes.common.SpikySpikes;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> SPIKES_ITEM_TAG = register("spikes");
        public static final TagKey<Item> ENCHANTABLE_SPIKES_ITEM_TAG = register("enchantable_spikes");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, SpikySpikes.id(name));
        }
    }

    public static class EntityTypes {
        public static final TagKey<EntityType<?>> SPIKE_DAMAGE_IMMUNE_ENTITY_TYPE_TAG = register("spike_damage_immune");

        private static TagKey<EntityType<?>> register(String name) {
            return TagKey.create(Registries.ENTITY_TYPE, SpikySpikes.id(name));
        }
    }
}
