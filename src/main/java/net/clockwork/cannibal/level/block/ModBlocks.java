package net.clockwork.cannibal.level.block;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.block.custom.BoneTrap;
import net.clockwork.cannibal.level.block.custom.DecorationalBlock;
import net.clockwork.cannibal.level.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(Registries.BLOCK, CannibalConundrum.MOD_ID);

    public static final Supplier<Block> SKULL_LAMP = registerBlock("skull_lamp", () -> new DecorationalBlock(BlockBehaviour.Properties.of().strength(1.0F).lightLevel((blockState) -> 15), VoxelShapes.SKULL_BLOCK));
    public static final Supplier<Block> BONE_TRAP = registerBlockWOItem("bone_trap", () -> new BoneTrap(BlockBehaviour.Properties.of().strength(1.0F).noOcclusion().noCollission())); //TODO animated

    private static <T extends Block> Supplier<T> registerBlock(String id, Supplier<T> block) {
        Supplier<T> blockRegister = BLOCKS.register(id, block);
        registerBlockItem(id, blockRegister);
        return blockRegister;
    }

    private static <T extends Block> Supplier<T> registerBlockWOItem(String id, Supplier<T> block) {
        return BLOCKS.register(id, block);
    }

    private static <T extends Block> void registerBlockItem(String id, Supplier<T> block) {
        ModItems.ITEMS.register(id, () -> new BlockItem(block.get(), new Item.Properties()));
    }
}
