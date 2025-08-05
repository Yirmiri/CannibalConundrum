package net.clockwork.cannibal.level.entity;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.entity.custom.Cannibal;
import net.clockwork.cannibal.level.entity.custom.CannibalButcher;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntity {

    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(Registries.ENTITY_TYPE, CannibalConundrum.MOD_ID);

    public static final Supplier<EntityType<Cannibal>> CANNIBAL = ENTITIES.register("cannibal",
            () -> EntityType.Builder.of(Cannibal::new, MobCategory.MONSTER).sized(0.5F, 1.8F).build(CannibalConundrum.MOD_ID + ":cannibal"));

    public static final Supplier<EntityType<CannibalButcher>> CANNIBAL_BUTCHER = ENTITIES.register("cannibal_butcher",
            () -> EntityType.Builder.of(CannibalButcher::new, MobCategory.MONSTER).sized(0.7F, 2.5F).build(CannibalConundrum.MOD_ID + ":cannibal_butcher"));
}
