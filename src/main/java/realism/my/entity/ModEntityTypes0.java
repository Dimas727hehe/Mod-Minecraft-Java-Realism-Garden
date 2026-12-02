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

public final class ModEntityTypes0 {
	public static final ResourceKey<EntityType<?>> WOMAN_SKIN_NPC_KEY = ResourceKey.create(
			Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(RealismGarden.MOD_ID, "woman_npc"));

	public static final EntityType<SkinNpcEntity0> WOMAN_SKIN_NPC = Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			WOMAN_SKIN_NPC_KEY,
			EntityType.Builder.of(SkinNpcEntity0::new, MobCategory.CREATURE)
					.sized(0.6F, 1.8F)
					.build(WOMAN_SKIN_NPC_KEY));

	private ModEntityTypes0() {
	}

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(WOMAN_SKIN_NPC, SkinNpcEntity0.createSkinNpcAttributes());
	}
}