package fuzs.spikyspikes.common.init;

import fuzs.puzzleslib.common.api.init.v4.ContentRegistrationHelper;
import fuzs.spikyspikes.common.SpikySpikes;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;

public class ModDamageTypes {
    public static final ResourceKey<DamageType> SPIKE_DAMAGE_TYPE = register("spike");

    private static ResourceKey<DamageType> register(String path) {
        return ResourceKey.create(Registries.DAMAGE_TYPE, SpikySpikes.id(path));
    }

    public static void bootstrap(BootstrapContext<DamageType> context) {
        ContentRegistrationHelper.registerDamageType(context, SPIKE_DAMAGE_TYPE);
    }
}
