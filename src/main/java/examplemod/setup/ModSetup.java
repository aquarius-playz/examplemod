package examplemod.setup;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ModSetup.MODID)
public class ModSetup {
    public static final String MODID = "examplemod";

    public ModSetup(FMLJavaModLoadingContext context) {
        IEventBus modEventBus = context.getModEventBus();
        Registrations.init(modEventBus);
    }
}
