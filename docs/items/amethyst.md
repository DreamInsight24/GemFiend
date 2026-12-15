# items/amethyst —— 紫水晶系列

对应软件包：`io.github.dreaminsight24.gemfiend.items.amethyst`

| 类                 | 说明                                 |
|-------------------|------------------------------------|
| `AmethystSword`   | 紫水晶剑（`gemfiend:amethyst_sword`）    |
| `PremiumAmethyst` | 优质紫水晶（`gemfiend:premium_amethyst`） |

---

## 紫水晶剑 `gemfiend:amethyst_sword`

### 属性

| 属性     | 数值                                   | 说明                                                                             |
|--------|--------------------------------------|--------------------------------------------------------------------------------|
| 攻击伤害   | 6（玩家基础 1 + 剑 3 + 材质 2）               | `AmethystSword.ATTACK_DAMAGE` 3.0 + `PremiumAmethyst.MATERIAL` 的伤害加成 2.0       |
| 攻击速度   | 2.0（修正值 -2.0）                        | `AmethystSword.ATTACK_SPEED`；玩家基础 4.0                                          |
| 耐久     | 250                                  | `PremiumAmethyst.MATERIAL`                                                     |
| 附魔能力   | 32                                   | `PremiumAmethyst.MATERIAL`                                                     |
| 挖掘速度   | 6.0                                  | `PremiumAmethyst.MATERIAL`（剑不读这个值）                                             |
| 掉落惩罚方块 | `#minecraft:incorrect_for_gold_tool` | `PremiumAmethyst.MATERIAL`                                                     |
| 修复材料   | 优质紫水晶                                | `PremiumAmethyst.TOOL_MATERIALS` → `#gemfiend:premium_amethyst_tool_materials` |
| 最大堆叠   | 1                                    | 所有工具                                                                           |
| 创造模式位置 | 模组专属页签 `gemfiend:main`               | —                                                                              |

### 合成

```
优质紫水晶
优质紫水晶
木棍
```

## 优质紫水晶 `premium_amethyst`

### 获取

- 待定