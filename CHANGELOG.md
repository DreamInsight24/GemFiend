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
  - 内容：紫水晶剑、高级紫水晶
  - 物品不再插入原版页签，改由本模组页签统一列出
- 标签 `#gemfiend:premium_amethyst_tool_materials`（含 `gemfiend:premium_amethyst`）：紫水晶剑的合成与修复材料
- 标签 `#gemfiend:amethyst_tool_materials`（含 `minecraft:amethyst_shard`）：目前没有代码引用
- 紫水晶剑追加进原版 `#minecraft:swords` 标签
- 16×16 物品纹理；中英文名称（紫水晶剑 / Amethyst Sword）

### 文档

- 新增 `docs/items/amethyst.md`，按软件包记录物品的数值、配方、数据文件与验收记录
