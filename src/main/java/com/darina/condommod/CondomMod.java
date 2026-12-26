package com.darina.condommod;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

@Mod(CondomMod.MODID)
public class CondomMod {
    public static final String MODID = "condommod";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredItem<Item> CONDOM =
            ITEMS.register("condom", () -> new CondomItem(new Item.Properties()));

    public CondomMod(IEventBus modBus) {
        ITEMS.register(modBus);
        modBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
                event.accept(CONDOM.get());
            }
        });
        modBus.addListener((RegisterPayloadHandlersEvent event) ->
                event.registrar("1").playToClient(CondomPayload.TYPE, CondomPayload.CODEC,
                        (payload, context) -> CondomTimers.start(payload.entityId(), payload.ticks())));
    }
}
