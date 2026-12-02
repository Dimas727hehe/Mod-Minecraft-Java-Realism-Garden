package realism.my.item;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import realism.my.entity.ModEntityTypes;
import realism.my.entity.ModEntityTypes0;
import realism.my.entity.ModEntityTypesEris;

public class SpawnItems {
    public static final ResourceKey<Item> WOMAN_SPAWN_EGG_KEY = ModItemIds.create("woman_spawn_egg");

    public static final Item WOMAN_SPAWN_EGG = ModItems.register(
            WOMAN_SPAWN_EGG_KEY,
            SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntityTypes0.WOMAN_SKIN_NPC));

    public static final ResourceKey<Item> MAN_SPAWN_EGG_KEY = ModItemIds.create("man_spawn_egg");

    public static final Item MAN_SPAWN_EGG = ModItems.register(
            MAN_SPAWN_EGG_KEY,
            SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntityTypes.MAN_SKIN_NPC));

    public static final ResourceKey<Item> ERIS_SPAWN_EGG_KEY = ModItemIds.create("eris_spawn_egg");

    public static final Item ERIS_SPAWN_EGG = ModItems.register(
            ERIS_SPAWN_EGG_KEY,
            SpawnEggItem::new,
            new Item.Properties().spawnEgg(ModEntityTypesEris.ERIS_NPC));

}
