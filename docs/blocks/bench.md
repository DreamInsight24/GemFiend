# blocks/bench —— 宝石工件台

对应软件包：`com.example.gemfiend.blocks.bench`

| 类 | 说明 |
| --- | --- |
| `GemBenchBlock` | 宝石工件台（`gemfiend:gem_bench`） |

注册表在 `com.example.gemfiend.blocks.GemFiendBlocks`（`GEM_BENCH` / `GEM_BENCH_ITEM`）。

---

## 宝石工件台 `gemfiend:gem_bench`

### 当前进度

方块本体、朝向、非完整方块的形状、合成配方都接上了；**界面、方块实体、交互还没做**，右键目前没有反应。

### 不完整方块

模型是桌子（有腿、有缝隙、有镜子），不是整块，所以：

- 注册属性里带 `noOcclusion()`：不遮挡相邻面，也不会被当成整块渲染/挡光。
- 重写了 `getShape` 和 `getCollisionShape`。**只取桌子主体**（桌面 + 四条腿），小件（小箱子、把手、镜子、宝石）不参与碰撞/选中：

| 部件 | 盒（模型像素，未旋转方向） |
| --- | --- |
| 桌面 | `(0, 12, 2) - (16, 13, 14)` |
| 桌腿 ×4 | `(1,0,3)-(3,12,5)`、`(13,0,3)-(15,12,5)`、`(1,0,11)-(3,12,13)`、`(13,0,11)-(15,12,13)` |

- 形状按朝向整体旋转（`buildShape(0/90/180/270)`，和 blockstate 的 y 旋转同一套坐标映射），因为这张桌子前后不对称。

**单位（踩过的坑）**：模型 JSON 里的坐标是 0..16 的像素，但 Java 的 `Shapes.box(...)` 要的是 **0..1 的方块单位**（原版 `Block.box(...)` 内部也是先 /16 再交给 `Shapes.box`）。代码里先按 0..16 旋转，再统一 `x / 16.0` 再建盒；直接把像素值传给 `Shapes.box` 会把整个形状放大 16 倍（之前在形状里犯过这个错）。

### 朝向（和熔炉一致）

- 方块状态属性：`facing`，取值 `north / east / south / west`，默认 `north`。
- 放置时：`facing = context.getHorizontalDirection().getOpposite()` —— 玩家面朝哪边，方块正面就朝哪边（正面永远面向玩家），和 `FurnaceBlock` 是同一行写法。
- 旋转/镜像跟随朝向自动处理（`HorizontalDirectionalBlock` 自带 `rotate` / `mirror`）。
- `HorizontalDirectionalBlock.codec()` 在 26.1.2 是抽象方法，本类用 `simpleCodec(GemBenchBlock::new)` 实现（同原版方块）。

**模型朝向已转正。** 当初导出的模型是「南面朝前」（小抽屉/镜子那面朝南），和原版方块模型约定「北面=正面、`y=0`」相反；原先是靠 blockstate 的 y 旋转整体偏 180° 来补偿。现在模型 JSON 本体已经绕 Y 轴整体转 180°，默认就是北面朝前，blockstate 回到标准对应：

| facing | 模型 y 旋转 |
| --- | --- |
| `north` | 0° |
| `east` | 90° |
| `south` | 180° |
| `west` | 270° |

和原版 `orientable` 一模一样，不再有特例；`GemBenchBlock` 里 `SHAPE_*` 的对应也改成同一套（北 0 / 东 90 / 南 180 / 西 270）。

**模型旋转（保持表现不变）**：对每个元素做了 `x' = 16 - x`、`z' = 16 - z` 的 180° 旋转，同时按 MC 面 UV 约定处理了贴图朝向：

- 侧面（north/south、east/west）面键互换，`uv` 数值不变（原来是 north 的面变 south，贴图方向随几何一起转，表现一致）；
- 顶/底面（up/down）方向不变，`uv` 写成 `[u1, v1, u0, v0]`（两个角互换）；
- 元素的 `rotation`：`origin` 同步变换；绕 `x` / `z` 的角度取反；绕 `y` 的角度不变（0° 仍写 0）；
- 碰撞形状只取桌面+四腿，这组盒子本身关于 Y 轴 180° 对称，所以形状数值不变。

这个变换用脚本做了逐元素校验（128 个盒角的世界坐标、96 个面的「角点↔UV」对应关系、整体包围盒都满足 R180(旧) = 新），结果通过后才写回；旧模型备份在 `build/tmp/gem_bench_south_backup.json`。

**源文件也转正了**：素材库里的 `宁为玉全素材库/gem_bench.bbmodel` 用同一套规则同步绕 Y 转 180°（`from`/`to`/`origin` 同变换、元素旋转数组 `[rx, ry, rz]` → `[-rx, ry, -rz]`、面的 uv 同样处理，uuid/outliner/贴图不动），同样 128 角 + 96 面校验通过；备份在 `build/tmp/gem_bench_south_backup.bbmodel`。以后从 `.bbmodel` 重新导出也不会再把方向带反。

### 方块属性

| 属性 | 值 |
| --- | --- |
| 硬度 / 爆炸抗性 | 3.5 / 3.5（`strength(3.5F)`） |
| 声音 | 木头 `SoundType.WOOD` |
| 挖掘工具 | `#minecraft:mineable/axe`（斧头最快；未设 `requiresCorrectToolForDrops`，空手也能挖掉并掉落） |
| 掉落 | 自身（`data/gemfiend/loot_table/blocks/gem_bench.json`） |
| 碰撞箱 / 选中框 | 桌面 + 四条腿（随朝向旋转，高 13/16 = 0.8125），非整块；小件不参与 |
| 遮挡 | `noOcclusion()`，不挡光、不挡脸 |
| 物品形式 | `BlockItem`，id 与方块相同 `gemfiend:gem_bench`，`useBlockDescriptionPrefix()` → 语言键 `block.gemfiend.gem_bench` |
| 名称 | 中文：宝石工件台；英文：Gem Bench |
| 合成 | `data/gemfiend/recipe/gem_bench.json`，结果 `gemfiend:gem_bench`（见下） |
| 创造模式 | 模组页签 `gemfiend:main` 第 3 项 |

### 配方

|  |  |  |
| --- | --- | --- |
| 钻石 | 紫水晶碎片 | 铁锭 |
| 任意木板台阶 | 任意木板台阶 | 任意木板台阶 |
| 任意木栅栏 | （空） | 任意木栅栏 |

- 用标签 `#minecraft:wooden_slabs` / `#minecraft:wooden_fences`，不限定木种
- **注意**：`result.id` 必须写方块/物品的注册 id `gemfiend:gem_bench`；写成别的 id 会整条配方解析失败，日志报 `Unknown registry key`

### 资源文件

| 文件 | 作用 |
| --- | --- |
| `assets/gemfiend/models/block/gem_bench.json` | 方块模型（从素材库 `宁为玉全素材库/gem_bench.bbmodel` 重新导出：桌腿 12px、桌面 12..13、UV 按 32→16 缩放；并已整体绕 Y 转 180° 成北面朝前） |
| `assets/gemfiend/textures/block/gem_bench_main.png` | 方块贴图（用户提供） |
| `assets/gemfiend/blockstates/gem_bench.json` | 四向变体 + y 旋转（north=0 / east=90 / south=180 / west=270，同原版 `orientable`） |
| `assets/gemfiend/items/gem_bench.json` | 物品模型定义，指向 `gemfiend:item/gem_bench` |
| `assets/gemfiend/models/item/gem_bench.json` | 物品模型：父级 `gemfiend:block/gem_bench`，补了 `minecraft:block/block` 的 display 变换（用户模型没有 `parent`，不补会出现 GUI 里过大/角度不对） |
| `data/gemfiend/loot_table/blocks/gem_bench.json` | 掉落自身（照原版 `crafting_table` 格式，`random_sequence: gemfiend:blocks/gem_bench`） |
| `data/gemfiend/recipe/gem_bench.json` | 合成配方（见上） |
| `data/minecraft/tags/block/mineable/axe.json` | 追加进原版斧可挖标签 |

**命名统一**：方块/物品注册 id、blockstate、物品模型定义、物品模型、掉落表、配方结果、语言键现在全部叫 `gem_bench`，与模型/贴图文件名一致。

### 已验收

服务端 `runServer` 自检（临时日志，已删除）：

```
[devcheck] block=gemfiend:gem_bench item=gemfiend:gem_bench itemIsBlockItem=true
           facingProp=true defaultFacing=north loot=OK
           tab=[gemfiend:amethyst_sword, gemfiend:premium_amethyst, gemfiend:gem_bench]
```

形状改成「桌面 + 四腿」、修正单位、并按新模型（桌腿 12px）同步后：

```
[devcheck] bench=north=[0.0000,0.0000,0.1250 .. 1.0000,0.8125,0.8750]
                 east=[0.1250,0.0000,0.0000 .. 0.8750,0.8125,1.0000]
                 south=[0.0000,0.0000,0.1250 .. 1.0000,0.8125,0.8750]
                 west=[0.1250,0.0000,0.0000 .. 0.8750,0.8125,1.0000]
```

- 方块与同名 BlockItem 注册成功、`BlockItem` 指向正确的方块 ✔
- 有 `facing` 属性、默认 `north` ✔
- 掉落表能按 `gemfiend:blocks/gem_bench` 取到（非空表）✔
- 配方加载：`runServer` 报 `Loaded 1517 recipes`（比之前多 1 条），无 `Couldn't parse data file` 报错 ✔
- 创造模式页签里出现 ✔
- `canOcclude=false`（`noOcclusion` 生效）✔
- 形状在**方块单位**内：整块石头是 0..1，本方块最高 0.8125（桌面顶 13/16），北/南向 z 占 0.125..0.875，东/西向整体转 90° ✔
- 小件（箱子/镜子/宝石/把手）不参与碰撞与选中 ✔
- 模型转正：128 个盒角经元素旋转后的世界坐标、96 个面的角点↔UV 对应关系、整体包围盒（`[0,0,2..16,20.1,14]`）都满足「旧模型绕 Y 转 180° == 新模型」，脚本校验通过后写回；blockstate 同步改成标准映射 ✔

**未验收**：客户端渲染与实机放置（模型朝向、GUI 物品外观、碰撞箱与视觉是否吻合），需要 `runClient` 人工确认；转正后的模型表现是否与转正前完全一致，也以此为准。

### 实机自测建议

1. `gradlew runClient`，创造模式物品栏 → GemFiend 页签 → 拿到宝石工件台。
2. 分别面向北/东/南/西放下，观察带小抽屉/镜子的正面对着自己。
3. 从侧面走过，确认能贴近桌腿、不会被整块挡住；从桌腿缝隙看过去能看到后面。
4. 用斧头挖掉，确认掉落自身。

### 待办（下一步）

- 方块实体 + 合成逻辑（"工件"配方）
- 界面 / MenuType / ScreenHandler
- 用宝石/优质紫水晶围绕工作台合成 → 配方 + 配方解锁进度
- 是否 `requiresCorrectToolForDrops()` + 工具等级标签（现在空手也能挖）
