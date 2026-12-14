# Changelog

本项目遵循 [Keep a Changelog](https://keepachangelog.com/zh-CN/1.1.0/)，版本号遵循 [Semantic Versioning](https://semver.org/lang/zh-CN/)。

## [1.0.0] - 2026-12-14

### 新增

- **紫水晶剑** `gemfiend:amethyst_sword`
  - 攻击伤害 6（玩家基础 1 + 剑 3 + 材质 2），攻速 2.4（修正 -1.6），耐久 250——数值全部来自 `PremiumAmethyst.MATERIAL`
  - 可用高级紫水晶修复
  - 合成：`#gemfiend:premium_amethyst_tool_materials` ×2 + 木棍 ×1，竖排剑形
  - 配方解锁进度：拿到高级紫水晶后出现在配方书「战斗」分类
- **高级紫水晶** `gemfiend:premium_amethyst`
  - 紫水晶系列的进阶材料，紫水晶剑的材质来源
  - 物品模型定义与中英文名尚未补齐（待办）
- **模组专属创造模式页签** `gemfiend:main`
  - 标题 `itemGroup.gemfiend.main`（en: `GemFiend`，zh: `宁为玉全`）
  - 图标：高级紫水晶 `gemfiend:premium_amethyst`
  - 内容：紫水晶剑、高级紫水晶、宝石工件台
  - 物品不再插入原版页签，改由本模组页签统一列出
- **宝石工件台** `gemfiend:gem_bench`
  - 有水平四向 `facing`，放置时正面朝向玩家（同熔炉），默认 `north`
  - 非完整方块：`noOcclusion()`；碰撞/选中形状只取桌子主体（桌面 + 四条桌腿，小件不参与），坐标按方块单位（模型像素 /16）并随朝向旋转
  - 模型适配：桌腿 8→12px、桌面抬到 12..13px；模型 JSON 从 `gem_bench.bbmodel` 重新导出；碰撞形状同步（桌面顶 13/16 = 0.8125）
  - 模型朝向修正：模型本体从“南面朝前”整体绕 Y 转 180° 成“北面朝前”（元素坐标、元素旋转、面键与 UV 同步处理），blockstate 回到标准映射 north=0 / east=90 / south=180 / west=270，表现不变；素材库源文件 `gem_bench.bbmodel` 同步转正
  - 硬度 3.5、木头音效、`#minecraft:mineable/axe`
  - 掉落自身；有物品形式，中英文名（宝石工件台 / Gem Bench）；进入模组页签
  - 合成：钻石 + 紫水晶碎片 + 铁锭 / 木台阶 ×3 / 木栅栏 ×2（配方 `data/gemfiend/recipe/gem_bench.json`）
  - 模型/纹理沿用手工提供的 `gem_bench` 资源；暂无界面、方块实体、交互
- 标签 `#gemfiend:premium_amethyst_tool_materials`（含 `gemfiend:premium_amethyst`）：紫水晶剑的合成与修复材料
- 标签 `#gemfiend:amethyst_tool_materials`（含 `minecraft:amethyst_shard`）：目前没有代码引用
- 紫水晶剑追加进原版 `#minecraft:swords` 标签
- 16×16 物品纹理；中英文名称（紫水晶剑 / Amethyst Sword）

### 文档

- 新增 `docs/items/amethyst.md`，按软件包记录物品的数值、配方、数据文件与验收记录
