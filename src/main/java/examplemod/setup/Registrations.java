package examplemod.setup;

import com.mojang.serialization.MapCodec;

import examplemod.mob.ModMob;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class Registrations {
	
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, ModSetup.MODID);
//    public static final DeferredRegister<SoundEvent> SOUNDS  = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, ModSetup.MODID);
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, ModSetup.MODID);
    public static final DeferredRegister<MapCodec<? extends BiomeModifier>> SPAWNS = DeferredRegister.create(ForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, ModSetup.MODID);
    
    public static void init(IEventBus modEventBus) {
    	ENTITIES.register(modEventBus);
        ITEMS.register(modEventBus);
//        SOUNDS.register(modEventBus);
        SPAWNS.register(modEventBus);
    }

    //sounds
//    public static final RegistryObject<SoundEvent> IDLE = SOUNDS.register(
//    		"entity.examplemob.idle", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.tryBuild(ModSetup.MODID, "entity.examplemob.idle")));
//    
//    public static final RegistryObject<SoundEvent> HURT = SOUNDS.register(
//    		"entity.examplemob.hurt", () -> SoundEvent.createVariableRangeEvent(ResourceLocation.tryBuild(ModSetup.MODID, "entity.examplemob.hurt")));

    
    //entities
	public static final RegistryObject<EntityType<ModMob>> MOB = ENTITIES.register("examplemob", () ->  {
		return EntityType.Builder.of(ModMob::new, MobCategory.CREATURE)
		.sized(1F, 1F) //width, height
		.build(mobid("examplemob"));
	});
    
	//spawn eggs
  	public static final RegistryObject<Item> MOB_SPAWN_EGG_ITEM = ITEMS.register("examplemob_spawn_egg",
  			() -> new SpawnEggItem(MOB.get(),
  			new Item.Properties().setId(itemid("examplemob_spawn_egg"))));
    
  	
  	public static ResourceKey<EntityType<?>> mobid(String name) {
        return ResourceKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(ModSetup.MODID, name));
    }
  	
  	public static ResourceKey<Item> itemid(String name) {
        return ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(ModSetup.MODID, name));
    }
}
