package net.clockwork.cannibal.event;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.entity.ModEntity;
import net.clockwork.cannibal.level.entity.custom.Cannibal;
import net.clockwork.cannibal.level.entity.custom.CannibalButcher;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;

@EventBusSubscriber(modid = CannibalConundrum.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class CommonModEvents {

    @SubscribeEvent
    public static void entityAttributes(net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(ModEntity.CANNIBAL.get(), Cannibal.createAttributes().build());
        event.put(ModEntity.CANNIBAL_BUTCHER.get(), CannibalButcher.createAttributes().build());
    }

}
