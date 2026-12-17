package equipment_editor.mixin.stack;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.Containers;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Containers.class)
public class ContainersMixin {
    @ModifyExpressionValue(method = "dropItemStack", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/RandomSource;nextInt(I)I"))
    private static int equipment_editor$dropChunk(int original, Level level, double x, double y, double z, ItemStack stack) {
        return (int) (original * Math.max(1.0f, stack.getMaxStackSize() / 64.0f));
    }
}
