package dev.zoty.hni.registry;

import dev.zoty.hni.HniMod;
import dev.zoty.hni.entities.ThrownBrickEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, HniMod.MOD_ID);

    public static final RegistryObject<EntityType<ThrownBrickEntity>> THROWN_BRICK =
            ENTITIES.register("thrown_brick", () ->
                    EntityType.Builder.<ThrownBrickEntity>of(ThrownBrickEntity::new, MobCategory.MISC)
                            .sized(.25f, .25f)
                            .clientTrackingRange(4)
                            .updateInterval(10)
                            .build("thrown_brick"));
}
