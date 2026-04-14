# 品牌战略模块第一期设计方案

> 生成时间：2026-04-14
> 状态：已确认

## 1. 背景与目标

湖北中烟数字化营销平台品牌战略模块第一期，实现以下核心功能：
- 卷烟属性设置（品规基础信息 + 扩展属性管理）
- 销区提报滚动五年销量规划（地市填报）
- 总监审批五年规划（省级审批）
- 品牌部编制五年销量规划（参考省级数据编制正式规划）

**当前约束：**
- 商品中心暂不对接，使用模拟数据
- 不做权限控制（所有角色可见所有数据）
- 不生成 BladeX 权限相关配置（后端无 @PreAuth 等注解，前端无 permission 字段/按钮权限）

## 2. 技术栈

| 层 | 技术 |
|----|------|
| 后端 | Java 17 + SpringBoot 3.2 + BladeX 4.9.0 + MyBatis-Plus |
| 前端 | Vue 3 + Element Plus + Avue（Saber3） |
| 数据库 | MySQL 8.0 |
| 数据库名 | loong_brand |
| 建表方言 | MySQL |

## 3. 数据库设计

### 3.1 ER 图

```
mc04_ism_brand_plan_product (品规属性)
       │
       │ 1:N
       ▼
mc04_ism_brand_plan (规划主表)
       │
       │ 1:N
       ▼
mc04_ism_brand_plan_item (规划明细)
```

```
mc04_ism_brand_plan (规划主表)
       │
       │ 1:N
       ▼
mc04_ism_brand_plan_audit (审批记录)
```

### 3.2 表结构

#### mc04_ism_brand_plan_product（品规属性设置表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| ac_cgt_carton_code | varchar(50) | 卷烟条码 |
| ac_cgt_name | varchar(100) | 卷烟名称 |
| ac_cgt_price_segment_name | varchar(50) | 价位段 |
| ac_cgt_medium_brance_flag | varchar(10) | 是否中支 (Y/N) |
| ac_cgt_tiny_flag | varchar(10) | 是否细支 (Y/N) |
| ac_cgt_tar_val | decimal(5,2) | 焦油含量 |
| ac_cgt_tax_allot_price | decimal(12,2) | 调拨价(标准条) |
| ac_cgt_trade_price | decimal(12,2) | 批发价(标准条) |
| ac_cgt_product_type_code | varchar(20) | 品规类型 (IS_MA_PRODUCT_TYPE字典) |
| ac_cgt_new_product_flag | varchar(10) | 是否新品 (Y/N) |
| ac_cgt_focus_product_flag | varchar(10) | 是否关注品规 (Y/N) |
| ac_cgt_on_sale_flag | varchar(10) | 是否在销 (Y/N) |
| za_occurrence_year | int | 规划年度 |
| mc04_org_type_code | varchar(50) | 组织编码(地市编码) |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

#### mc04_ism_brand_plan（销量规划主表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| mc04_brand_plan_name | varchar(200) | 规划名称 |
| za_occurrence_year | int | 规划起始年份 |
| mc04_brand_plan_begin_year | int | 起始年份 |
| mc04_brand_plan_end_year | int | 截止年份 |
| mc04_org_type_code | varchar(50) | 组织编码(地市编码) |
| mc04_org_type_name | varchar(100) | 组织名称(地市名称) |
| mc04_brand_plan_status | varchar(20) | 状态 (待填报/保存/待区域审核/区域驳回/区域已审核) |
| mc04_plan_type | varchar(20) | 规划类型 (REPORT-销区提报/BRAND-品牌部编制) |
| mc04_version | int | 版本号 |
| mc04_parent_plan_id | bigint | 关联的销区规划ID (品牌部编制时关联) |
| audit_opinion | varchar(500) | 审核意见 |
| create_name | varchar(50) | 创建人 |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

#### mc04_ism_brand_plan_item（销量规划明细表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| mc04_brand_plan_id | bigint | 规划主表ID |
| ac_cgt_carton_code | varchar(50) | 卷烟条码 |
| ac_cgt_name | varchar(100) | 卷烟名称 |
| mc04_cgt_brand_plan_report_qty | decimal(12,2) | 规划销量(N年) |
| mc04_cgt_brand_plan_report_qty_n1 | decimal(12,2) | 规划销量(N+1年) |
| mc04_cgt_brand_plan_report_qty_n2 | decimal(12,2) | 规划销量(N+2年) |
| mc04_cgt_brand_plan_report_qty_n3 | decimal(12,2) | 规划销量(N+3年) |
| mc04_cgt_brand_plan_report_qty_n4 | decimal(12,2) | 规划销量(N+4年) |
| create_time | datetime | 创建时间 |
| update_time | datetime | 更新时间 |

#### mc04_ism_brand_plan_audit（审批记录表）

| 字段 | 类型 | 说明 |
|------|------|------|
| id | bigint | 主键 |
| mc04_brand_plan_id | bigint | 规划主表ID |
| mc04_audit_status | varchar(20) | 审批状态 (APPROVED-通过/REJECTED-驳回) |
| mc04_audit_opinion | varchar(500) | 审批意见 |
| mc04_auditor_name | varchar(50) | 审批人 |
| mc04_audit_time | datetime | 审批时间 |
| create_time | datetime | 创建时间 |

## 4. 功能详细设计

### 4.1 卷烟属性设置

**功能路径：** 品牌战略 → 卷烟属性设置

**数据来源：**
- 在销品规：来自模拟接口 `GET /mock/product/list`（商品中心待对接）
- 规划品规：来自本表（`ac_cgt_on_sale_flag = 'N'` 的记录）

**列表查询：**
- 查询条件：卷烟名称、卷烟条码、品规类型、是否新品、是否关注品规、是否在销
- 分页展示
- 列表字段：序号、卷烟条码(可点击)、卷烟名称、价位段、是否中支、是否细支、焦油含量、调拨价(标准条)、批发价(标准条)、品规类型、是否新品、是否关注品规、是否在销、操作(修改/删除)
- 在销品规不显示删除按钮

**新增：**
- 只能新增规划品规（`ac_cgt_on_sale_flag = 'N'`）
- 默认生成临时条码：`ls + 时间戳`
- 默认 `ac_cgt_on_sale_flag = 'N'`

**修改：**
- 在销品规：基础属性不可改，只改扩展属性（是否新品、品规类型）
- 规划品规：所有属性可改

**删除：**
- 仅规划品规可删除
- 删除前调用接口判断是否已用于销量规划编制，是则不允许删除

### 4.2 销区提报滚动五年销量规划

**功能路径：** 品牌战略 → 销区提报滚动五年销量规划

**列表页：**
- 查询条件：规划起始年份、地市(树)、状态
- 列表字段：序号、规划名称、年度、起始年份、截止年份、地市、状态、创建人、创建日期、操作(修改/删除/撤回)
- 状态字典：待填报、保存、待区域审核、区域驳回、区域已审核
- 默认按创建时间倒序

**填报页：**
- 页面头部：规划起始年份、地市、状态
- 历史参考区域：显示前3年实际/累积销量（N-3、N-2、N-1年），不可编辑
- 规划区域：N~N+4年5列，可编辑
- 品规范围：排除规划品规与不在销品规
- 仅在"待填报/保存/区域驳回"状态下可编辑

**版本控制：**
- 同一地市、同一规划年度可有多个版本
- 提交后其他版本不允许修改
- 驳回后所有版本可修改

**提交逻辑：**
- 点击提交，状态变为"待区域审核"
- 提交后本版本锁定，不可编辑

### 4.3 总监审批五年规划

**功能路径：** 品牌战略 → 总监审批

**列表页：**
- 查询条件：规划起始年份、地市(树)、状态
- 列表字段：序号、规划名称、年度、地市、状态、创建人、创建日期、操作(查看详情/审批)
- 只显示状态为"待区域审核"的记录

**详情页：**
- 只读查看各地市的规划数据
- 不可修改，不显示操作按钮

**审批操作：**
- 通过：记录审批意见，状态改为"区域已审核"
- 驳回：记录审批意见，状态改为"区域驳回"

### 4.4 品牌部编制五年销量规划

**功能路径：** 品牌战略 → 品牌部编制

**列表页：**
- 查询条件：规划起始年份、地市(树)、状态
- 列表字段：序号、规划名称、年度、起始年份、截止年份、状态、创建人、创建日期、操作(修改/删除)
- 规划类型：BRAND

**编制页：**
- 页面头部：规划起始年份、地市、状态
- 参考数据区：显示对应省级销区的汇总数据（N~N+4年各品规汇总）
- 规划区：N~N+4年5列，可编辑
- 默认填充：各品规的N年数据自动填入省级汇总值
- 品牌部可修改填充后的数值

**关联关系：**
- 品牌部编制关联省级汇总（省=所有地市汇总）
- 与销区提报版本独立，不相互影响

## 5. 项目结构

### 5.1 后端（loong-server）

```
src/main/java/com/loong/
├── App.java
└── modules/
    └── brand-strategy/
        ├── controller/
        │   ├── ProductExtendController.java      # 卷烟属性设置
        │   ├── BrandPlanReportController.java     # 销区提报
        │   ├── BrandPlanAuditController.java      # 总监审批
        │   └── BrandPlanController.java           # 品牌部编制
        ├── service/
        │   ├── IProductExtendService.java
        │   ├── IBrandPlanService.java
        │   └── impl/
        ├── mapper/
        │   ├── ProductExtendMapper.java
        │   ├── BrandPlanMapper.java
        │   └── BrandPlanItemMapper.java
        ├── entity/
        │   ├── ProductExtend.java                 # 卷烟属性实体
        │   ├── BrandPlan.java                     # 规划主表实体
        │   ├── BrandPlanItem.java                 # 规划明细实体
        │   └── BrandPlanAudit.java                # 审批记录实体
        ├── dto/
        ├── vo/
        └── mock/
            └── MockProductService.java            # 商品中心模拟服务
```

### 5.2 前端（loong-test-web）

```
src/
├── api/
│   └── brand-strategy/
│       ├── productExtend.js
│       ├── brandPlanReport.js
│       ├── brandPlanAudit.js
│       └── brandPlan.js
├── option/
│   └── brand-strategy/
│       ├── productExtend.js
│       ├── brandPlanReport.js
│       ├── brandPlanAudit.js
│       └── brandPlan.js
└── views/
    └── brand-strategy/
        ├── productExtend/
        │   └── index.vue
        ├── brandPlanReport/
        │   ├── index.vue
        │   └── detail.vue
        ├── brandPlanAudit/
        │   └── index.vue
        └── brandPlan/
            ├── index.vue
            └── detail.vue
```

## 6. API 设计

### 6.1 卷烟属性设置

| 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 列表查询 | GET | /brand-strategy/product-extend/list | 分页查询品规 |
| 模拟品规列表 | GET | /mock/product/list | 获取在销品规 |
| 新增品规 | POST | /brand-strategy/product-extend/save |
| 修改品规 | PUT | /brand-strategy/product-extend/update |
| 删除品规 | DELETE | /brand-strategy/product-extend/remove/{id} |
| 判断品规是否已参与规划 | GET | /brand-strategy/brand-plan/has-product/{cartonCode} |

### 6.2 销区提报

| 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 列表查询 | GET | /brand-strategy/brand-plan-report/list |
| 规划明细查询 | GET | /brand-strategy/brand-plan-report/detail/{id} |
| 规划明细保存 | POST | /brand-strategy/brand-plan-report/save |
| 提交 | POST | /brand-strategy/brand-plan-report/submit/{id} |
| 撤回 | POST | /brand-strategy/brand-plan-report/recall/{id} |
| 删除 | DELETE | /brand-strategy/brand-plan-report/remove/{id} |
| 历史参考销量 | GET | /brand-strategy/brand-plan-report/history/{planId} |

### 6.3 总监审批

| 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 待审批列表 | GET | /brand-strategy/brand-plan-audit/list |
| 审批 | POST | /brand-strategy/brand-plan-audit/approve |
| 驳回 | POST | /brand-strategy/brand-plan-audit/reject |

### 6.4 品牌部编制

| 接口 | 方法 | 路径 | 说明 |
|------|------|------|------|
| 列表查询 | GET | /brand-strategy/brand-plan/list |
| 规划明细查询 | GET | /brand-strategy/brand-plan/detail/{id} |
| 保存 | POST | /brand-strategy/brand-plan/save |
| 提交 | POST | /brand-strategy/brand-plan/submit/{id} |
| 删除 | DELETE | /brand-strategy/brand-plan/remove/{id} |
| 省级汇总数据 | GET | /brand-strategy/brand-plan/province-summary/{year} |

## 7. 前后端约定

### 7.1 响应格式

```json
{
  "code": 200,
  "data": {},
  "msg": "操作成功"
}
```

### 7.2 分页格式

```json
{
  "code": 200,
  "data": {
    "records": [],
    "total": 100,
    "size": 10,
    "current": 1
  }
}
```

### 7.3 前后端不含权限配置

- 后端 Controller 不使用 `@PreAuth`、`@RequiresPermissions` 等权限注解
- 前端 Avue Option 不配置 `addBtn`、`editBtn`、`delBtn` 等权限字段
- 前端按钮操作不依赖 `selfPerCodes`

## 8. 模拟数据说明

商品中心对接前，使用内存模拟数据：

```java
// MockProductService 返回在销品规示例
[
  { cartonCode: "6901028000102", name: "黄鹤楼(软蓝)", priceSegment: "11-15元", ... },
  { cartonCode: "6901028000103", name: "黄鹤楼(硬雅)", priceSegment: "16-20元", ... }
]
```

## 9. 建库 SQL

详见 `docs/sql/2026-04-14-brand-strategy-ddl.sql`

## 10. 待决事项

无。
