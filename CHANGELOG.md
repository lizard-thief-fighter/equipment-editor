# changelog

## 0.6.4
- stacks stop at 99 now, all the stuff for 1000 is gone, small font too. if you have bigger stacks split them before updating

## 0.6.3
- less mixins. dont stack lava buckets, fish buckets or enchanted books, nothing looks out for those anymore

## 0.6.2
- unbreakable gear goes in the enchanting table again
- placing powder snow from a stack doesnt eat the last bucket

## 0.6.1
- config is toml now, `equipment_editor.toml`. the old json isnt read anymore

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
