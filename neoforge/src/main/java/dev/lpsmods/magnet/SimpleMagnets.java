package dev.lpsmods.magnet;


import dev.lpsmods.magnet.datafixer.NeoForgeLegacyIds;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(Constants.MOD_ID)
public class SimpleMagnets {

    public SimpleMagnets(IEventBus eventBus) {
        eventBus.addListener(this::onCommonSetup);
        NeoForgeLegacyIds.registerLegacyAliases(eventBus);
    }

    private void onCommonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(Bootstrap::init);
    }
}