package dev.lpsmods.magnet;

import com.mrcrayfish.framework.FrameworkSetup;
import dev.lpsmods.magnet.datafixer.FabricLegacyIds;
import net.fabricmc.api.ModInitializer;

public class SimpleMagnets implements ModInitializer {
    
    @Override
    public void onInitialize() {
        FrameworkSetup.run();
        Bootstrap.init();
        FabricLegacyIds.registerLegacyAliases();
    }
}
