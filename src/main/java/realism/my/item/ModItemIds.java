package realism.my.item;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import realism.my.RealismGarden;

public class ModItemIds {
	public static ResourceKey<Item> create(String name) {
		
		return ResourceKey.create(Registries.ITEM, RealismGarden.id(name));
	}
}
