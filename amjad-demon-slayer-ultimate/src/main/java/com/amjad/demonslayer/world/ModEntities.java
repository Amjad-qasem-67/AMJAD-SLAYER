package com.amjad.demonslayer.world;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricEntityTypeBuilder;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class ModEntities {
    public static EntityType<DemonTrainerEntity> DEMON_TRAINER;

    public static void registerAll() {
        DEMON_TRAINER = Registry.register(
            Registry.ENTITY_TYPE,
            new Identifier("amjad_ds", "demon_trainer"),
            FabricEntityTypeBuilder.create(SpawnGroup.CREATURE, DemonTrainerEntity::new)
                .dimensions(EntityDimensions.fixed(0.6f, 1.8f))
                .build()
        );
        FabricDefaultAttributeRegistry.register(
            DEMON_TRAINER,
            PathAwareEntity.createMobAttributes()
                .add(EntityAttributes.GENERIC_MAX_HEALTH, 100.0)
                .add(EntityAttributes.GENERIC_MOVEMENT_SPEED, 0.25)
        );
    }
}
