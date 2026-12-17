package equipment_editor.mixin.stack;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.serialization.Codec;
import equipment_editor.EquipmentModifier;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.ExtraCodecs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = DataComponents.class, priority = 1)
public class DataComponentsMixin {
    @ModifyExpressionValue(method = "lambda$static$1", at = @At(value = "INVOKE",
        target = "Lnet/minecraft/util/ExtraCodecs;intRange(II)Lcom/mojang/serialization/Codec;"))
    private static Codec<Integer> equipment_editor$widenMaxStackSize(Codec<Integer> original) {
        return ExtraCodecs.intRange(1, EquipmentModifier.MAX_STACK_SIZE);
    }
}
