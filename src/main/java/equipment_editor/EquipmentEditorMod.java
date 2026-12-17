package equipment_editor;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.neoforged.neoforge.common.NeoForge;

@Mod(EquipmentEditorMod.MOD_ID)
public final class EquipmentEditorMod {
    public static final String MOD_ID = "equipment_editor";

    public EquipmentEditorMod(IEventBus modBus) {
        EquipmentConfig.load();
        modBus.addListener(EquipmentModifier::modifyDefaultComponents);
        NeoForge.EVENT_BUS.addListener(EquipmentModifier::modifyAttributes);
        NeoForge.EVENT_BUS.addListener(EquipmentModifier::modifyMiningSpeed);
        NeoForge.EVENT_BUS.addListener(InnateEnchantments::onTagsUpdated);
        NeoForge.EVENT_BUS.addListener(StackSizes::onTagsUpdated);
        NeoForge.EVENT_BUS.addListener(InnateEnchantments::onGetEnchantmentLevel);
        if (FMLEnvironment.dist == Dist.CLIENT) NeoForge.EVENT_BUS.addListener(EquipmentEditorMod::countTooltip);
    }

    private static void countTooltip(ItemTooltipEvent event) {
        int count = event.getItemStack().getCount();
        if (count > 999 && !event.getToolTip().isEmpty())
            event.getToolTip().add(1, Component.literal(String.format(java.util.Locale.ROOT, "%,d", count)).withStyle(ChatFormatting.GRAY));
    }
}
