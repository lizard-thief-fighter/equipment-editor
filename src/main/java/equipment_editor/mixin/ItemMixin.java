package equipment_editor.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Item.class)
public abstract class ItemMixin {
    @ModifyReturnValue(method = "isEnchantable", at = @At("RETURN"))
    private boolean equipment_editor$unbreakable(boolean original, ItemStack stack) {
        return original || stack.has(DataComponents.UNBREAKABLE) && stack.getMaxStackSize() == 1;
    }
}
