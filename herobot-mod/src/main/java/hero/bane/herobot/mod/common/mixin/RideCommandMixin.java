package hero.bane.herobot.mod.common.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import hero.bane.herobot.common.rule.HeroBotSettings;
import net.minecraft.server.commands.RideCommand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(RideCommand.class)
public class RideCommandMixin {

    @WrapOperation(
            method = "mount",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/Entity;is(Ljava/lang/Object;)Z"
            )
    )
    private static boolean allowPlayerMounts(Entity instance, Object o, Operation<Boolean> original) {
        EntityType<?> type = instance.getType();
        return type != EntityTypes.PLAYER || !HeroBotSettings.editablePlayerNbt;
    }
}
