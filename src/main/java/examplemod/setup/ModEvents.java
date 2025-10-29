package examplemod.setup;

import examplemod.mob.ModMob;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.entity.SpawnPlacementRegisterEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = ModSetup.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModEvents {
	
	@SubscribeEvent
	public static void entityAttributeCreationEvent(EntityAttributeCreationEvent event) {
		event.put(Registrations.MOB.get(), ModMob.createAttributes().build());
	}
	
	@SubscribeEvent
	public static void registerEntities(SpawnPlacementRegisterEvent event) {
		event.register(Registrations.MOB.get(), SpawnPlacementTypes.ON_GROUND, Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, ModMob::checkMobSpawnRules, SpawnPlacementRegisterEvent.Operation.AND);
	}
	

	@SubscribeEvent
	public static void registerCreativeModeTab(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
		    event.accept(Registrations.MOB_SPAWN_EGG_ITEM.get());
		}
	}
}