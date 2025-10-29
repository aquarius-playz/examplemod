package examplemod.mob;

import examplemod.setup.ModSetup;
import net.minecraft.client.renderer.entity.AgeableMobRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public class ModMobRenderer extends AgeableMobRenderer<ModMob, ModMobRenderState, ModMobModel> {
    public static final ResourceLocation DEFAULT = ResourceLocation.tryBuild(ModSetup.MODID, "textures/entity/default.png");

    public ModMobRenderer(EntityRendererProvider.Context p_174336_) {
        super(p_174336_, new ModMobModel(p_174336_.bakeLayer(ModMobModel.LAYER_LOCATION)), new ModMobModel(p_174336_.bakeLayer(ModMobModel.BABY_LAYER_LOCATION)), 0.3F);
    }

    public ResourceLocation getTextureLocation(ModMobRenderState p_366563_) {
    	return DEFAULT;
    }

    public ModMobRenderState createRenderState() {
        return new ModMobRenderState();
    }

    public void extractRenderState(ModMob mob, ModMobRenderState state, float p_362989_) {
        super.extractRenderState(mob, state, p_362989_);
        //setup render state if needed for example this
        state.isInSittingPose = mob.isInSittingPose();
    }
}