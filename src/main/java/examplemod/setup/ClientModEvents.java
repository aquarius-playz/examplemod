package examplemod.setup;

import examplemod.mob.ModMobModel;
import examplemod.mob.ModMobRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ModSetup.MODID, value = Dist.CLIENT,  bus = Mod.EventBusSubscriber.Bus.MOD)
public class ClientModEvents {

	@SubscribeEvent
	public static void registerEntityRenderer(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(Registrations.MOB.get(), m -> new ModMobRenderer(m));
	}
	
	@SubscribeEvent
	public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
		event.registerLayerDefinition(ModMobModel.LAYER_LOCATION, ModMobModel::createBodyLayer);
		event.registerLayerDefinition(ModMobModel.BABY_LAYER_LOCATION, ()-> ModMobModel.createBodyLayer().apply(ModMobModel.BABY_TRANSFORMER));
	}
}
