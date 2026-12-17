package equipment_editor.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.serialization.Codec;
import equipment_editor.EquipmentModifier;
import net.minecraft.util.ExtraCodecs;
import equipment_editor.AttackDurability;
import equipment_editor.InnateEnchantments;
import equipment_editor.StackSizes;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.Consumer;

@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @ModifyExpressionValue(method = "lambda$static$3", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/util/ExtraCodecs;intRange(II)Lcom/mojang/serialization/Codec;"))
    private static Codec<Integer> equipment_editor$widenCount(Codec<Integer> original) {
        return ExtraCodecs.intRange(1, EquipmentModifier.MAX_STACK_SIZE);
    }

    @Inject(method = "addToTooltip", at = @At("HEAD"), cancellable = true)
    private void equipment_editor$innateTooltip(DataComponentType<?> type, Item.TooltipContext context,
                                                Consumer<Component> lines, TooltipFlag flag, CallbackInfo ci) {
        if (type == DataComponents.ENCHANTMENTS
            && InnateEnchantments.addTooltip((ItemStack) (Object) this, context, lines, flag)) {
            ci.cancel();
        }
    }

    @ModifyReturnValue(method = "getMaxStackSize", at = @At("RETURN"))
    private int equipment_editor$stackSizes(int original) {
        return StackSizes.apply((ItemStack) (Object) this, original);
    }

    @ModifyReturnValue(method = "hurtEnemy", at = @At("RETURN"))
    private boolean equipment_editor$toolHit(boolean original) {
        return original || AttackDurability.cost((ItemStack) (Object) this) > 0;
    }

    @Inject(method = "postHurtEnemy", at = @At("HEAD"))
    private void equipment_editor$toolHitStart(LivingEntity target, Player attacker, CallbackInfo ci) {
        AttackDurability.begin((ItemStack) (Object) this);
    }

    @Inject(method = "postHurtEnemy", at = @At("RETURN"))
    private void equipment_editor$toolHitEnd(LivingEntity target, Player attacker, CallbackInfo ci) {
        AttackDurability.end((ItemStack) (Object) this, attacker);
    }

    @ModifyVariable(method = "hurtAndBreak(ILnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;Ljava/util/function/Consumer;)V",
        at = @At("HEAD"), argsOnly = true)
    private int equipment_editor$toolHitCost(int amount) {
        return AttackDurability.override((ItemStack) (Object) this, amount);
    }
}
