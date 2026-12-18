package dev.juaanp.seamlesstrading.mixin;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.MerchantScreen;
import net.minecraft.world.item.trading.MerchantOffers;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={MerchantScreen.class})
public abstract class MerchantScreenMixinClient {
    @Unique
    private int seamlessTrading$previousOfferSize = 0;
    @Shadow
    private int scrollOff;
    @Shadow
    @Final
    private static int NUMBER_OF_OFFER_BUTTONS;

    @Inject(method={"extractScroller"}, at={@At(value="TAIL")})
    private void seamlessTrading$autoScroll(GuiGraphicsExtractor graphics, int xo, int yo, int mouseX, int mouseY, MerchantOffers merchantOffers, CallbackInfo ci) {
        int offerSize = merchantOffers.size();
        if (this.seamlessTrading$previousOfferSize != offerSize) {
            if (this.seamlessTrading$previousOfferSize >= NUMBER_OF_OFFER_BUTTONS - 1) {
                this.scrollOff = offerSize - NUMBER_OF_OFFER_BUTTONS;
            }
            this.seamlessTrading$previousOfferSize = offerSize;
        }
    }
}