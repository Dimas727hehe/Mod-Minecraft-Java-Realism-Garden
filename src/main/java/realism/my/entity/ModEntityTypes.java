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

public final class ModEntityTypes {
	public static final ResourceKey<EntityType<?>> MAN_SKIN_NPC_KEY = ResourceKey.create(
			Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(RealismGarden.MOD_ID, "man_npc"));

	public static final EntityType<SkinNpcEntity> MAN_SKIN_NPC = Registry.register(
			BuiltInRegistries.ENTITY_TYPE,
			MAN_SKIN_NPC_KEY,
			EntityType.Builder.of(SkinNpcEntity::new, MobCategory.CREATURE)
					.sized(0.6F, 1.8F)
					.build(MAN_SKIN_NPC_KEY));

	private ModEntityTypes() {
	}

	public static void initialize() {
		FabricDefaultAttributeRegistry.register(MAN_SKIN_NPC, SkinNpcEntity.createSkinNpcAttributes());
	}
}
