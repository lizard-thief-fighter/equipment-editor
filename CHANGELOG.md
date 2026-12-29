# changelog

## 0.6.0
- `"*"` in `stackSizes` hits everything that already stacks
- unbreakable stuff has no durability at all now, so it can stack

## 0.5.0
- stacks go up to 1000 now, `maxStackSize` n `stackSizes` too
- small font for counts, 1K in slots
- `isTool` rule key: true = 2 durability per hit like tools, false = 1 like swords

## 0.4.0
- `nutrition` n `saturationModifier` rule keys for food
- `stackSizes` map, takes items, #tags or namespace:*

## 0.3.0
- innate enchantments via `enchantments` rule key
- stacks w applied ones (higher wins), blocks conflicts, italic in tooltip
