package realism.my.client;

import java.util.function.IntFunction;
import java.util.function.ToIntFunction;

import net.minecraft.client.model.HumanoidModel;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Mob;

public class SkinNpcRenderer<T extends Mob>
        extends HumanoidMobRenderer<T, SkinNpcRenderState, HumanoidModel<SkinNpcRenderState>> {

    private final ToIntFunction<T> variantGetter;
    private final IntFunction<Identifier> textureGetter;

    public SkinNpcRenderer(EntityRendererProvider.Context ctx, ModelLayerLocation layer,
            ToIntFunction<T> variantGetter, IntFunction<Identifier> textureGetter) {
        super(ctx, new HumanoidModel<>(ctx.bakeLayer(layer)), 0.5F);
        this.variantGetter = variantGetter;
        this.textureGetter = textureGetter;
    }

    @Override
    public SkinNpcRenderState createRenderState() {
        return new SkinNpcRenderState();
    }

    @Override
    public void extractRenderState(T entity, SkinNpcRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        state.texture = textureGetter.apply(variantGetter.applyAsInt(entity));
    }

    @Override
    public Identifier getTextureLocation(SkinNpcRenderState state) {
        return state.texture;
    }
}