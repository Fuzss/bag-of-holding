package fuzs.bagofholding.common.data.tags;

import fuzs.bagofholding.common.init.ModItems;
import fuzs.bagofholding.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

public class ModItemTagsProvider extends AbstractTagsProvider<Item> {

    public ModItemTagsProvider(DataProviderContext context) {
        super(Registries.ITEM, context);
    }

    @Override
    public void addTags(HolderLookup.Provider provider) {
        this.tag(ItemTags.VANISHING_ENCHANTABLE).addTag(ModTags.Items.BAGS_ITEM_TAG);
        this.tag(ModTags.Items.BAGS_ITEM_TAG)
                .add(ModItems.LEATHER_BAG_OF_HOLDING_ITEM,
                        ModItems.IRON_BAG_OF_HOLDING_ITEM,
                        ModItems.GOLDEN_BAG_OF_HOLDING_ITEM);
        this.tag(ModTags.Items.RECIPES_IGNORE_COMPONENTS_ITEM_TAG).addTag(ModTags.Items.BAGS_ITEM_TAG);
    }
}
