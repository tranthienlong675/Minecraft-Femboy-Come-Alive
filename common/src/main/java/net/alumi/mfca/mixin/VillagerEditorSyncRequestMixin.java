package net.alumi.mfca.mixin;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.alumi.mfca.MFCA;
import net.conczin.mca.entity.VillagerEntityMCA;
import net.conczin.mca.network.c2s.VillagerEditorSyncRequest;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.util.function.Predicate;


@Mixin(VillagerEditorSyncRequest.class)
public class VillagerEditorSyncRequestMixin {

    @Unique
    private Entity mfca$currentTarget;

    @WrapOperation(
            method = "handleServer",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/conczin/mca/network/c2s/VillagerEditorSyncRequest;sanitizeVisualIdentifiers(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/nbt/CompoundTag;)V"
            )
    )
    private void captureTarget(
            VillagerEditorSyncRequest instance,
            CompoundTag merged,
            CompoundTag serverData,
            Operation<Void> original,
            @Local(ordinal = 0) Entity target
    ) {
        mfca$currentTarget = target;

        try {
            original.call(instance, merged, serverData);
        } finally {
            mfca$currentTarget = null;
        }
    }

    @WrapWithCondition(
            method = "sanitizeVisualIdentifiers",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/conczin/mca/network/c2s/VillagerEditorSyncRequest;clearInvalidIdentifier(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/nbt/CompoundTag;Ljava/lang/String;Ljava/util/function/Predicate;)V",
                    ordinal = 1
            )
    )
    private boolean shouldIgnoreClothesSanitization(
            VillagerEditorSyncRequest instance,
            CompoundTag villagerData,
            CompoundTag fallback,
            String key,
            Predicate<String> validator
    ) {
        if (mfca$currentTarget instanceof VillagerEntityMCA villager) {
            return !villager.getTraits().hasTrait(MFCA.FEMBOY);
        }

        return true;
    }
}

