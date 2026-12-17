package equipment_editor.mixin.stack;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import equipment_editor.EquipmentModifier;
import net.neoforged.neoforge.items.ComponentItemHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(ComponentItemHandler.class)
public class ComponentItemHandlerMixin {
    @ModifyReturnValue(method = "getSlotLimit", at = @At("RETURN"))
    private int equipment_editor$slotLimit(int original) {
        return original == 99 ? EquipmentModifier.MAX_STACK_SIZE : original;
    }
}
