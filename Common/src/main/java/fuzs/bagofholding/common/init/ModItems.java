package fuzs.bagofholding.common.init;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemContainerContents;
import net.minecraft.world.item.component.TooltipDisplay;

public class ModItems {
    public static final Holder.Reference<Item> LEATHER_BAG_OF_HOLDING_ITEM = ModRegistry.REGISTRIES.registerLazily(Registries.ITEM,
            "leather_bag_of_holding");
    public static final Holder.Reference<Item> IRON_BAG_OF_HOLDING_ITEM = ModRegistry.REGISTRIES.registerLazily(Registries.ITEM,
            "iron_bag_of_holding");
    public static final Holder.Reference<Item> GOLDEN_BAG_OF_HOLDING_ITEM = ModRegistry.REGISTRIES.registerLazily(Registries.ITEM,
            "golden_bag_of_holding");

    public static void bootstrap() {
        // NO-OP
    }

    public static Item.Properties bagOfHoldingProperties() {
        return new Item.Properties().stacksTo(1)
                .component(DataComponents.CONTAINER, ItemContainerContents.EMPTY)
                .enchantable(1)
                .component(DataComponents.TOOLTIP_DISPLAY,
                        TooltipDisplay.DEFAULT.withHidden(DataComponents.CONTAINER, true));
    }
}
