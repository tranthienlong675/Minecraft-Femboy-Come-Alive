package net.alumi.mfca.mixin;

import fabric.net.conczin.mca.SoundsMCA;
import fabric.net.conczin.mca.entity.VillagerEntityMCA;
import fabric.net.conczin.mca.entity.ai.Traits;
import fabric.net.conczin.mca.entity.ai.relationship.AgeState;
import fabric.net.conczin.mca.entity.ai.relationship.Gender;
import net.alumi.mfca.MFCA;
import net.alumi.mfca.config.BaseMCAConfig;
import net.alumi.mfca.config.MFCAConfig;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.SpawnGroupData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(VillagerEntityMCA.class)
public abstract class VillagerEntityMCAMixin {

    @Inject(
            method = "finalizeSpawn",
            at = @At(
                    value = "INVOKE",
                    target = "Lfabric/net/conczin/mca/entity/VillagerEntityMCA;initialize(Lnet/minecraft/world/entity/MobSpawnType;)V",
                    shift = At.Shift.AFTER
            )
    )
    private void mfca$removeFemboyTraitIfFemale(
            CallbackInfoReturnable<SpawnGroupData> cir
    ) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (villager.getGenetics().getGender() == Gender.FEMALE
                && villager.getTraits().hasTrait(MFCA.FEMBOY)) {
            villager.getTraits().removeTrait(MFCA.FEMBOY);
        }
    }

    @Inject(method = "getDeathSound", at = @At("HEAD"), cancellable = true)
    private void femboyDeathSound(CallbackInfoReturnable<SoundEvent> cir) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_SCREAM.get());
        }
    }

    @Inject(method = "getSurprisedSound", at = @At("HEAD"), cancellable = true)
    private void femboySurprisedSound(CallbackInfoReturnable<SoundEvent> cir) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_SURPRISE.get());
        }
    }

    @Inject(method = "getAmbientSound", at = @At("HEAD"), cancellable = true)
    private void femboyAmbientSound(CallbackInfoReturnable<SoundEvent> cir) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            if (villager.getAgeState() == AgeState.BABY) {
                cir.setReturnValue(SoundsMCA.VILLAGER_BABY_LAUGH.get());
                return;
            }

            if (villager.isSleeping()) {
                cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_SNORE.get());
                return;
            }

            if (villager.getVillagerBrain().isPanicking()) {
                cir.setReturnValue(villager.getDeathSound());
                return;
            }

            if (villager.isInfected() && villager.getRandom().nextBoolean()) {
                cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_COUGH.get());
                return;
            }

            if (villager.getTraits().hasTrait(Traits.SIRBEN)) {
                cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_SIRBEN.get());
                return;
            }

            cir.setReturnValue(SoundsMCA.SILENT.get());
        }
    }

    @Inject(method = "getHurtSound", at = @At("HEAD"), cancellable = true)
    private void femboyHurtSound(CallbackInfoReturnable<SoundEvent> cir) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_HURT.get());
        }
    }

    @Inject(method = "playWelcomeSound", at = @At("HEAD"), cancellable = true)
    private void femboyWelcomeSound(CallbackInfo ci) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            villager.playSound(SoundsMCA.VILLAGER_FEMALE_GREET.get());
            ci.cancel();
        }
    }

    @Inject(method = "getNotifyTradeSound", at = @At("HEAD"), cancellable = true)
    private void femboyNotifyTradeSound(CallbackInfoReturnable<SoundEvent> cir) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_YES.get());
        }
    }

    @Inject(method = "getNoSound", at = @At("HEAD"), cancellable = true)
    private void femboyNoSound(CallbackInfoReturnable<SoundEvent> cir) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            cir.setReturnValue(SoundsMCA.VILLAGER_FEMALE_NO.get());
        }
    }

    @Inject(method = "playCelebrateSound", at = @At("HEAD"), cancellable = true)
    private void femboyCelebrateSound(CallbackInfo ci) {
        VillagerEntityMCA villager = (VillagerEntityMCA) (Object) this;

        if (shouldUseFemaleVoice(villager)) {
            villager.playSound(SoundsMCA.VILLAGER_FEMALE_CELEBRATE.get());
            ci.cancel();
        }
    }

    private boolean shouldUseFemaleVoice(VillagerEntityMCA villager) {
        return BaseMCAConfig.useMCAVoice()
                && MFCAConfig.get().useFemaleVoiceForFemboy
                && villager.getTraits().hasTrait(MFCA.FEMBOY);
    }
}


