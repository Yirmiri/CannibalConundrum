package net.clockwork.cannibal.event;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.level.entity.ModEntity;
import net.clockwork.cannibal.level.entity.custom.Cannibal;
import net.clockwork.cannibal.level.entity.custom.CannibalButcher;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CannibalConundrum.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class CommonModEvents {

    @SubscribeEvent
    public static void entityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntity.CANNIBAL.get(), Cannibal.createAttributes().build());
        event.put(ModEntity.CANNIBAL_BUTCHER.get(), CannibalButcher.createAttributes().build());
    }

}
