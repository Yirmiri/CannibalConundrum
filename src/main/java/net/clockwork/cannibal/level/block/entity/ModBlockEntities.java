package net.clockwork.cannibal.level.block.entity;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.block.ModBlocks;
import net.clockwork.cannibal.level.block.entity.custom.BoneTrapEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlockEntities {

    public static final net.neoforged.neoforge.registries.DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, CannibalConundrum.MOD_ID);

    public static final Supplier<BlockEntityType<BoneTrapEntity>> BONE_TRAP_ENTITY = register("bone_trap_entity", ModBlocks.BONE_TRAP, BoneTrapEntity::new);

    private static <T extends BlockEntity> Supplier<BlockEntityType<T>> register(String name, Supplier<? extends Block> registryObject, BlockEntityType.BlockEntitySupplier<? extends BlockEntity> factory) {
        Supplier<? extends BlockEntityType<? extends BlockEntity>> ret = BLOCK_ENTITIES.register(name, () -> BlockEntityType.Builder.of(factory, registryObject.get()).build(null));
        return (Supplier<BlockEntityType<T>>) ret;
    }

}
