package equipment_editor;

import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

public final class AttackDurability {
    private AttackDurability() {}

    private static final ThreadLocal<ItemStack> PENDING = new ThreadLocal<>();

    public static int cost(ItemStack stack) {
        if (stack.isEmpty() || !stack.isDamageableItem()) return 0;
        EquipmentConfig.Rule rule = EquipmentModifier.ruleFor(stack.getItem());
        if (rule == null || rule.isTool == null) return 0;
        return rule.isTool ? 2 : 1;
    }

    public static void begin(ItemStack stack) {
        PENDING.set(cost(stack) > 0 ? stack : null);
    }

    public static int override(ItemStack stack, int amount) {
        if (PENDING.get() != stack) return amount;
        PENDING.remove();
        return cost(stack);
    }

    public static void end(ItemStack stack, LivingEntity attacker) {
        if (PENDING.get() != stack) return;
        PENDING.remove();
        int cost = cost(stack);
        if (cost > 0) stack.hurtAndBreak(cost, attacker, EquipmentSlot.MAINHAND);
    }
}
