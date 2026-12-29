package equipment_editor;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.event.TagsUpdatedEvent;
import org.slf4j.Logger;

import java.util.IdentityHashMap;
import java.util.Map;

public final class StackSizes {
    private StackSizes() {}

    private static final Logger LOGGER = EquipmentConfig.LOGGER;
    private static volatile Map<Item, Integer> sizes = Map.of();

    public static void onTagsUpdated(TagsUpdatedEvent event) {
        Map<Item, Integer> exact = new IdentityHashMap<>(), tagged = new IdentityHashMap<>(), spaced = new IdentityHashMap<>(), all = new IdentityHashMap<>();
        boolean warn = event.getUpdateCause() != TagsUpdatedEvent.UpdateCause.CLIENT_PACKET_RECEIVED;

        EquipmentConfig.STACK_SIZES.forEach((key, value) -> {
            if (value == null) return;
            int size = Mth.clamp(value, 1, EquipmentModifier.MAX_STACK_SIZE);
            if (warn && size != value) LOGGER.warn("stackSizes \"{}\": {} is outside 1-{}; using {}", key, value, EquipmentModifier.MAX_STACK_SIZE, size);

            if (key.equals("*")) {
                for (Item item : BuiltInRegistries.ITEM) {
                    if (item.components().getOrDefault(DataComponents.MAX_STACK_SIZE, 1) > 1) all.put(item, size);
                }
            } else if (key.startsWith("#")) {
                ResourceLocation id = ResourceLocation.tryParse(key.substring(1));
                if (id == null) { if (warn) LOGGER.warn("stackSizes: bad tag \"{}\"; ignored", key); return; }
                var tag = BuiltInRegistries.ITEM.getTag(TagKey.create(Registries.ITEM, id));
                if (tag.isEmpty()) { if (warn) LOGGER.warn("stackSizes: unknown or empty tag \"{}\"; ignored", key); return; }
                for (Holder<Item> h : tag.get()) tagged.merge(h.value(), size, Math::min);
            } else if (key.endsWith(":*")) {
                String ns = key.substring(0, key.length() - 2);
                boolean any = false;
                for (var e : BuiltInRegistries.ITEM.entrySet()) {
                    if (e.getKey().location().getNamespace().equals(ns)) { spaced.put(e.getValue(), size); any = true; }
                }
                if (!any && warn) LOGGER.warn("stackSizes: no items in namespace \"{}\"; ignored", ns);
            } else {
                ResourceLocation id = ResourceLocation.tryParse(key);
                if (id == null || !BuiltInRegistries.ITEM.containsKey(id)) { if (warn) LOGGER.warn("stackSizes: unknown item \"{}\"; ignored", key); return; }
                exact.put(BuiltInRegistries.ITEM.get(id), size);
            }
        });

        Map<Item, Integer> out = all;
        out.putAll(spaced);
        out.putAll(tagged);
        out.putAll(exact);

        out.keySet().removeIf(item -> {
            EquipmentConfig.Rule rule = EquipmentModifier.ruleFor(item);
            return (rule != null && rule.maxStackSize != null) || item.components().getOrDefault(DataComponents.MAX_DAMAGE, 0) > 0;
        });
        sizes = out;
    }

    public static int apply(ItemStack stack, int original) {
        if (stack.isEmpty()) return original;
        Integer size = sizes.get(stack.getItem());
        if (size == null) return original;

        Integer own = stack.get(DataComponents.MAX_STACK_SIZE);
        Integer def = stack.getItem().components().get(DataComponents.MAX_STACK_SIZE);
        if (own != null && !own.equals(def)) return original;
        return stack.isDamageableItem() ? original : size;
    }
}
