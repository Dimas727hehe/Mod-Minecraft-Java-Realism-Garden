package realism.my.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRenderers;
import realism.my.entity.ModEntityTypes;
import realism.my.entity.ModEntityTypes0;
import realism.my.entity.ModEntityTypesEris;
import realism.my.entity.SkinNpcEntity;
import realism.my.entity.SkinNpcEntity0;
import realism.my.entity.SkinNpcSkins;
import realism.my.entity.SkinNpcSkins0;
import realism.my.entity.SkinNpcEntityEris;
import realism.my.entity.SkinNpcSkinsEris;

public class RealismGardenClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// cowok: lengan biasa (4px)
		EntityRenderers.register(ModEntityTypes.MAN_SKIN_NPC,
				ctx -> new SkinNpcRenderer<SkinNpcEntity>(ctx, ModelLayers.PLAYER,
						SkinNpcEntity::getVariant, SkinNpcSkins::texture));

		// cewek: lengan slim (3px)
		EntityRenderers.register(ModEntityTypes0.WOMAN_SKIN_NPC,
				ctx -> new SkinNpcRenderer<SkinNpcEntity0>(ctx, ModelLayers.PLAYER_SLIM,
						SkinNpcEntity0::getVariant, SkinNpcSkins0::texture));

		// cowok: lengan biasa (4px)
		EntityRenderers.register(ModEntityTypesEris.ERIS_NPC,
				ctx -> new SkinNpcRenderer<SkinNpcEntityEris>(ctx, ModelLayers.PLAYER,
						SkinNpcEntityEris::getVariant, SkinNpcSkinsEris::texture));
	}
}