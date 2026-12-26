package com.darina.condommod.client;

import com.darina.condommod.CondomMod;
import com.darina.condommod.CondomTimers;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientPlayerNetworkEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@EventBusSubscriber(modid = CondomMod.MODID, value = Dist.CLIENT)
public class ClientTicks {
    @SubscribeEvent
    public static void onTick(ClientTickEvent.Post event) {
        if (!Minecraft.getInstance().isPaused()) {
            CondomTimers.tick();
        }
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        CondomTimers.clear();
    }
}
