package realism.my.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import realism.my.RealismGarden;

public final class ModEntityTypesEris {
	public static final ResourceKey<EntityType<?>> ERIS_NPC_KEY = ResourceKey.create(
			Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(RealismGarden.MOD_ID, "eris_npc"));

	public static final EntityType<SkinNpcEntityEris> ERIS_NPC = Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			ERIS_NPC_KEY,
			EntityType.Builder.of(SkinNpcEntityEris::new, MobCategory.CREATURE)
					.sized(0.6F, 1.8F)
					.build(ERIS_NPC_KEY));

	private ModEntityTypesEris() {
	}

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(ERIS_NPC, SkinNpcEntity0.createSkinNpcAttributes());
	}
}