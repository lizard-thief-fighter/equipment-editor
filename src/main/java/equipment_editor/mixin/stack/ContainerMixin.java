package equipment_editor.mixin.stack;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import equipment_editor.EquipmentModifier;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Container.class)
public interface ContainerMixin {
    @ModifyReturnValue(method = "getMaxStackSize()I", at = @At("RETURN"))
    private int equipment_editor$containerLimit(int original) {
        return EquipmentModifier.MAX_STACK_SIZE;
    }
}
