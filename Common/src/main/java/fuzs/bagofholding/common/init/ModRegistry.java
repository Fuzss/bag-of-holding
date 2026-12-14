package fuzs.bagofholding.common.init;

import fuzs.bagofholding.common.BagOfHolding;
import fuzs.bagofholding.common.attachment.SoulboundItems;
import fuzs.bagofholding.common.world.inventory.BagItemMenu;
import fuzs.bagofholding.common.world.item.storage.BagContainerStorage;
import fuzs.iteminteractions.common.api.v2.world.item.storage.ItemStorage;
import fuzs.iteminteractions.common.api.v2.world.item.storage.ItemStorageType;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentRegistry;
import fuzs.puzzleslib.common.api.attachment.v4.DataAttachmentType;
import fuzs.puzzleslib.common.api.init.v4.ContentRegistrationHelper;
import fuzs.puzzleslib.common.api.init.v4.registrar.RegistryManager;
import net.minecraft.core.Holder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.CreativeModeTab;

public class ModRegistry {
    static final RegistryManager REGISTRIES = RegistryManager.from(BagOfHolding.MOD_ID);
    public static final Holder.Reference<MenuType<BagItemMenu>> BAG_MENU_TYPE = REGISTRIES.registerMenuType("bag",
            BagItemMenu::new,
            BagItemMenu.Data.STREAM_CODEC);
    public static final Holder.Reference<CreativeModeTab> CREATIVE_MODE_TAB = REGISTRIES.registerCreativeModeTab(
            ModItems.GOLDEN_BAG_OF_HOLDING_ITEM);
    public static final Holder.Reference<ItemStorageType<?>> BAG_ITEM_STORAGE_TYPE = REGISTRIES.register(ItemStorage.REGISTRY_KEY,
            "bag",
            () -> new ItemStorageType<>(BagContainerStorage.CODEC));

    public static final DataAttachmentType<Entity, SoulboundItems> SOULBOUND_ITEMS_ATTACHMENT_TYPE = DataAttachmentRegistry.<SoulboundItems>entityBuilder()
            .persistent(SoulboundItems.CODEC)
            .build(BagOfHolding.id("soulbound_items"));

    public static void bootstrap() {
        ModItems.bootstrap();
        ContentRegistrationHelper.registerTransmuteRecipeSerializers(REGISTRIES);
    }
}
