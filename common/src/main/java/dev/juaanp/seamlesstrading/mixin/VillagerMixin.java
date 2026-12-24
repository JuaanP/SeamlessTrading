package dev.juaanp.seamlesstrading.mixin;


import net.minecraft.world.entity.npc.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value={Villager.class})
public abstract class VillagerMixin {
    @Shadow
    private boolean increaseProfessionLevelOnUpdate;

    @Shadow
    private void increaseMerchantCareer() {
    }

    @Shadow
    private void resendOffersToTradingPlayer() {
    }

    @Inject(method={"customServerAiStep"}, at={@At(value="HEAD")})
    private void seamlessTrading$ignoreMerchantTimer(CallbackInfo ci) {
        if (this.increaseProfessionLevelOnUpdate) {
            this.increaseMerchantCareer();
            this.resendOffersToTradingPlayer();
            this.increaseProfessionLevelOnUpdate = false;
        }
    }
}