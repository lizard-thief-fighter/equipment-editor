package equipment_editor.mixin.stack;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import equipment_editor.EquipmentEditorMod;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(GuiGraphics.class)
public abstract class GuiGraphicsMixin {
    @Unique
    private static final ResourceLocation equipment_editor$SMALL_FONT =
        ResourceLocation.fromNamespaceAndPath(EquipmentEditorMod.MOD_ID, "small_font");

    @WrapOperation(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/Font;width(Ljava/lang/String;)I"))
    private int equipment_editor$countWidth(Font font, String text, Operation<Integer> original) {
        if (!equipment_editor$isCount(text)) return original.call(font, text);
        return font.width(equipment_editor$small(text));
    }

    @WrapOperation(method = "renderItemDecorations(Lnet/minecraft/client/gui/Font;Lnet/minecraft/world/item/ItemStack;IILjava/lang/String;)V",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/GuiGraphics;drawString(Lnet/minecraft/client/gui/Font;Ljava/lang/String;IIIZ)I"))
    private int equipment_editor$countDraw(GuiGraphics self, Font font, String text, int x, int y, int color, boolean shadow, Operation<Integer> original) {
        if (!equipment_editor$isCount(text)) return original.call(self, font, text, x, y, color, shadow);
        return self.drawString(font, equipment_editor$small(text), x, y, color, shadow);
    }

    @Unique
    private static boolean equipment_editor$isCount(String text) {
        return text != null && text.matches("\\d+");
    }

    @Unique
    private static Component equipment_editor$small(String text) {
        int count = Integer.parseInt(text);
        String shown = count < 1000 ? text : (count % 1000 == 0 ? count / 1000 + "K" : String.format(java.util.Locale.ROOT, "%.1fK", count / 1000.0f));
        return Component.literal(shown).withStyle(style -> style.withFont(equipment_editor$SMALL_FONT));
    }
}
