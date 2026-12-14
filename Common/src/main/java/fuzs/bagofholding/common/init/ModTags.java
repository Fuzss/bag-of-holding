package fuzs.bagofholding.common.init;

import fuzs.bagofholding.common.BagOfHolding;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class ModTags {
    public static class Items {
        public static final TagKey<Item> BAGS_ITEM_TAG = register("bags");
        public static final TagKey<Item> RECIPES_IGNORE_COMPONENTS_ITEM_TAG = register("recipes_ignore_components");

        private static TagKey<Item> register(String name) {
            return TagKey.create(Registries.ITEM, BagOfHolding.id(name));
        }
    }
}
