package net.clockwork.cannibal;

import com.mojang.logging.LogUtils;
import net.clockwork.cannibal.level.block.ModBlocks;
import net.clockwork.cannibal.level.block.entity.ModBlockEntities;
import net.clockwork.cannibal.level.effect.ModEffects;
import net.clockwork.cannibal.level.entity.ModEntity;
import net.clockwork.cannibal.level.item.ModItems;
import net.clockwork.cannibal.level.sounds.ModSounds;
import net.clockwork.cannibal.level.tab.ModTabs;
import net.clockwork.cannibal.networking.ModMessages;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModLoadingContext;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import org.slf4j.Logger;
import software.bernie.geckolib.GeckoLib;

@Mod(CannibalConundrum.MOD_ID)
public class CannibalConundrum {
    public static final String MOD_ID = "cannibal";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CannibalConundrum() {
        //GeckoLib.initialize();

        IEventBus modEventBus = ModLoadingContext.get().getActiveContainer().getEventBus();

        NeoForge.EVENT_BUS.register(this);

        ModItems.ITEMS.register(modEventBus);

        ModBlocks.BLOCKS.register(modEventBus);

        ModBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        ModTabs.TABS.register(modEventBus);

        ModEffects.EFFECTS.register(modEventBus);

        ModSounds.SOUNDS.register(modEventBus);

        ModEntity.ENTITIES.register(modEventBus);

        //ModItems.loadAnimatedItems();

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ModMessages.register();
        });
    }
}
