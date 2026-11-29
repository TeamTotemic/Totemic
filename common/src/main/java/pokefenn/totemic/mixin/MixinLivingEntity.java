package pokefenn.totemic.mixin;

import java.util.Optional;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import pokefenn.totemic.init.ModMobEffects;

@Mixin(LivingEntity.class)
public abstract class MixinLivingEntity extends Entity {
    @Shadow
    private Optional<BlockPos> lastClimbablePos;

    @Inject(method = "onClimbable", at = @At("HEAD"), cancellable = true)
    private void onOnClimbable(CallbackInfoReturnable<Boolean> ci) {
        if(ModMobEffects.canClimbWalls((LivingEntity) (Object) this)) {
            this.lastClimbablePos = Optional.of(this.blockPosition());
            ci.setReturnValue(true);
        }
    }

    private MixinLivingEntity(EntityType<?> type, Level level) {
        super(type, level);
    }
}
