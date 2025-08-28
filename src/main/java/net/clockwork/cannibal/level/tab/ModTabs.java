package net.clockwork.cannibal.level.tab;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.block.ModBlocks;
import net.clockwork.cannibal.level.item.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CannibalConundrum.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CANNIBAL_TAB = TABS.register("cc", () -> CreativeModeTab.builder()
            .title(Component.translatable("creativemodetab.clockwork"))
                    .icon(() -> new ItemStack(ModItems.STONE_SAW.get())).displayItems((parameters, output) -> {
                        for (DeferredHolder<Block, ?> block : ModBlocks.BLOCKS.getEntries()) {
                            output.accept(block.get());
                        }

                        for (DeferredHolder<Item, ?> item : ModItems.ITEMS.getEntries()) {
                            output.accept(item.get());
                        }
                    }).build());
}
