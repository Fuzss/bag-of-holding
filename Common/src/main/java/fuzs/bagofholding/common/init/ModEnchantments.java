package fuzs.bagofholding.common.init;

import fuzs.bagofholding.common.BagOfHolding;
import fuzs.puzzleslib.common.api.init.v4.ContentRegistrationHelper;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.Enchantment;

public class ModEnchantments {
    public static final ResourceKey<Enchantment> PRESERVATION_ENCHANTMENT = register("preservation");

    private static ResourceKey<Enchantment> register(String path) {
        return ResourceKey.create(Registries.ENCHANTMENT, BagOfHolding.id(path));
    }

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        HolderGetter<Item> itemLookup = context.lookup(Registries.ITEM);
        ContentRegistrationHelper.registerEnchantment(context,
                PRESERVATION_ENCHANTMENT,
                Enchantment.enchantment(Enchantment.definition(itemLookup.getOrThrow(ModTags.Items.BAGS_ITEM_TAG),
                        5,
                        3,
                        Enchantment.dynamicCost(5, 8),
                        Enchantment.dynamicCost(55, 8),
                        2,
                        EquipmentSlotGroup.ANY)));
    }
}
