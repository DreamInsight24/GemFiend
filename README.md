# GemFiend

宝石主题的 Fabric 装备模组（Minecraft **26.1.2** / Fabric Loader 0.20.1 / Fabric API）。

目前内容只有一个物品：**紫水晶剑 (Amethyst Sword)**。

## 紫水晶剑

| 属性 | 数值 | 对标 |
| --- | --- | --- |
| 攻击伤害 | **7**（1 空手 + 3 剑 + 3 材质） | 与钻石剑一致 |
| 攻击速度 | 1.6（-2.4 修正） | 与原版剑一致 |
| 耐久 | **32** | 与金剑一致 |
| 附魔能力 | 22 | 与金剑一致（短命但好附魔） |
| 可修复 | 紫水晶碎片 | 自定义标签 `#gemfiend:amethyst_tool_materials` |

合成表与原版剑相同，把材料换成紫水晶碎片：

```
 A        A = 紫水晶碎片 (minecraft:amethyst_shard)
 A        S = 木棍 (minecraft:stick)
 S
```

### 实现要点

- 26.x 没有 `SwordItem`：剑就是一个普通 `Item`，属性由 `Item.Properties#sword(ToolMaterial, attackDamage, attackSpeed)` 生成，
  数值全部来自 `ToolMaterial`（record）。所以「钻石剑伤害 + 金剑耐久」= 一个自制 `ToolMaterial`。
- 物品 id 必须写进 `Item.Properties#setId(...)`，并用 `Registry.register(BuiltInRegistries.ITEM, ResourceKey, Item)` 注册（1.21.2+ 起的要求）。
- 物品通过 `CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.COMBAT)` 插入到创造模式「战斗」页，排在钻石剑之后。
- 1.21.4+ 的物品模型是两段式：`assets/gemfiend/items/<id>.json`（模型定义）+ `assets/gemfiend/models/item/<id>.json`（模型本身，父级 `minecraft:item/handheld`）。
- 配方解锁用 `data/gemfiend/advancement/recipes/combat/amethyst_sword.json`，这样拿到紫水晶碎片后配方书里就会出现。

## 目录

```
src/main/java/com/example/gemfiend/GemFiend.java     模组入口
src/main/java/com/example/gemfiend/ModItems.java     物品 / ToolMaterial / 创造栏注册
src/main/resources/assets/gemfiend/…                 模型、纹理、语言文件
src/main/resources/data/gemfiend/…                   配方、配方解锁进度、标签
src/main/resources/data/minecraft/tags/item/swords.json   把剑加进原版 #minecraft:swords 标签
```

## 构建 / 运行

```bash
gradlew build        # 产物：build/libs/gemfiend-1.0.0.jar
gradlew runClient    # 启动开发客户端
gradlew runServer    # 启动开发服务端（首次需在 run/eula.txt 同意 EULA，仓库里已带）
```

## License

模组代码与美术资源：CC0。模板部分来自 Fabric 官方示例模组。
