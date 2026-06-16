package com.example.renderer;

import com.example.FeatheryElytra;
import com.example.entities.VoidVultureEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayers;
import net.minecraft.client.render.entity.model.PhantomEntityModel;
import net.minecraft.client.render.entity.state.PhantomEntityRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Identifier;

public class VoidVultureRenderer extends MobEntityRenderer<VoidVultureEntity, PhantomEntityRenderState, PhantomEntityModel> {

    private static final Identifier TEXTURE = Identifier.of(FeatheryElytra.MOD_ID, "textures/entity/void_vulture.png");

    public VoidVultureRenderer(EntityRendererFactory.Context context) {
        super(context, new PhantomEntityModel(context.getPart(EntityModelLayers.PHANTOM)), 0.75f);
    }

    @Override
    public PhantomEntityRenderState createRenderState() {
        return new PhantomEntityRenderState();
    }

    @Override
    public Identifier getTexture(PhantomEntityRenderState state) {
        return TEXTURE;
    }

    @Override
    public void updateRenderState(VoidVultureEntity entity, PhantomEntityRenderState state, float f) {
        super.updateRenderState(entity, state, f);

        state.wingFlapProgress = (float)(entity.age + entity.getId()) * 0.5f;
        state.size = entity.getPhantomSize();
    }

    @Override
    protected void scale(PhantomEntityRenderState state, MatrixStack matrices) {
        super.scale(state, matrices);
        matrices.scale(3f, 3f, 3f);
        matrices.translate(0f, 1.2f, 0.0f);
    }
}
