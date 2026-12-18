package dev.juaanp.seamlesstrading.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.npc.villager.Villager;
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
    private void increaseMerchantCareer(ServerLevel level) {
    }

    @Shadow
    private void resendOffersToTradingPlayer() {
    }

    @Inject(method={"customServerAiStep"}, at={@At(value="HEAD")})
    private void seamlessTrading$ignoreMerchantTimer(ServerLevel level, CallbackInfo ci) {
        if (this.increaseProfessionLevelOnUpdate) {
            this.increaseMerchantCareer(level);
            this.resendOffersToTradingPlayer();
            this.increaseProfessionLevelOnUpdate = false;
        }
    }
}