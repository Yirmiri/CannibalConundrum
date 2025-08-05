package net.clockwork.cannibal.event;

import net.clockwork.cannibal.CannibalConundrum;
import net.clockwork.cannibal.client.ClientData;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = CannibalConundrum.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public class ClientForgeEvents {

    @SubscribeEvent
    public static void clientLeave(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientData.reset();
    }

}
