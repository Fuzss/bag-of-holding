package fuzs.bagofholding.common.client;

import fuzs.bagofholding.common.BagOfHolding;
import fuzs.bagofholding.common.client.gui.screens.inventory.BagItemScreen;
import fuzs.bagofholding.common.init.ModRegistry;
import fuzs.puzzleslib.common.api.client.core.v1.ClientModConstructor;
import fuzs.puzzleslib.common.api.client.init.v2.registry.ClientRegistryManager;
import fuzs.puzzleslib.common.api.config.v3.ConfigHolder;

public class BagOfHoldingClient implements ClientModConstructor {

    @Override
    public void onConstructMod() {
        ConfigHolder.registerConfigurationScreen(BagOfHolding.MOD_ID, "iteminteractions");
        ClientRegistryManager.from(BagOfHolding.MOD_ID)
                .registerMenuScreen(ModRegistry.BAG_MENU_TYPE, BagItemScreen::new);
    }
}
