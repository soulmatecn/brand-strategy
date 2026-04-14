-- =========================================
-- 品牌战略模块第一期 DDL
-- 数据库: loong_brand
-- 生成时间: 2026-04-14
-- =========================================

USE loong_brand;

-- ----------------------------
-- 1. 品规属性设置表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_product;
CREATE TABLE mc04_ism_brand_plan_product (
  `product_id`                       VARCHAR(32)  NOT NULL COMMENT '主键ID',
  `ma02_toba_prod_trade_type_code`  VARCHAR(2)   DEFAULT NULL COMMENT '烟草制品交易业务类型代码 0:国产卷烟，1国产雪茄烟',
  `ac_cgt_carton_code`              VARCHAR(32)  NOT NULL COMMENT '卷烟编码',
  `ac_cgt_name`                     VARCHAR(128) NOT NULL COMMENT '卷烟名称',
  `ac_cgt_price_segment_code`       VARCHAR(32)  DEFAULT NULL COMMENT '卷烟价位段代码',
  `ac_cgt_price_segment_name`       VARCHAR(32)  DEFAULT NULL COMMENT '卷烟价位段名称',
  `ac_cgt_brand_code`               VARCHAR(32)  DEFAULT NULL COMMENT '卷烟系列代码',
  `ac_cgt_brand_name`               VARCHAR(64)  DEFAULT NULL COMMENT '卷烟系列名称',
  `ac_cgt_tax_allot_price`          DECIMAL(18,6) DEFAULT NULL COMMENT '含税调拨价格',
  `ac_cgt_trade_price`              DECIMAL(18,6) DEFAULT NULL COMMENT '统一批发价',
  `ac_cgt_medium_brance_flag`       CHAR(1)     DEFAULT NULL COMMENT '是否中支',
  `ac_cgt_tiny_flag`                CHAR(1)     DEFAULT NULL COMMENT '是否细支',
  `ac_cgt_tar_val`                  DECIMAL(18,6) DEFAULT NULL COMMENT '焦油量(mg/支)',
  `ac_cgt_new_product_flag`         CHAR(1)     DEFAULT NULL COMMENT '是否新品',
  `ac_cgt_product_type_code`        CHAR(1)     DEFAULT NULL COMMENT '品规类型编码 1战略 2重点 3支撑 4补充',
  `ac_cgt_focus_product_flag`       CHAR(1)     DEFAULT NULL COMMENT '是否关注品规',
  `ac_cgt_on_sale_flag`             CHAR(1)     DEFAULT NULL COMMENT '是否在销',
  `ac_cgt_product_seq`              INT         DEFAULT NULL COMMENT '卷烟顺序',
  `ac_cgt_is_plan_flag`             CHAR(1)     DEFAULT NULL COMMENT '是否是规划卷烟 0:否 1:是',
  `create_id`                       VARCHAR(32)  DEFAULT NULL COMMENT '创建人ID',
  `create_name`                     VARCHAR(64)  DEFAULT NULL COMMENT '创建人名称',
  `create_time`                     DATETIME     DEFAULT NULL COMMENT '创建时间',
  `update_id`                       VARCHAR(32)  DEFAULT NULL COMMENT '修改人ID',
  `update_name`                     VARCHAR(64)  DEFAULT NULL COMMENT '修改人名称',
  `update_time`                     DATETIME     DEFAULT NULL COMMENT '修改时间',
  `icom_code`                        VARCHAR(32)  DEFAULT NULL COMMENT '工业公司code',
  PRIMARY KEY (`product_id`),
  UNIQUE KEY `uk_carton_code` (`ac_cgt_carton_code`),
  KEY `idx_is_plan_flag` (`ac_cgt_is_plan_flag`),
  KEY `idx_on_sale_flag` (`ac_cgt_on_sale_flag`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='品牌战略卷烟属性设置';

-- ----------------------------
-- 2. 年度品规布局规划主表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan;
CREATE TABLE mc04_ism_brand_plan (
  `mc04_brand_plan_id`              VARCHAR(32)  NOT NULL COMMENT '年度品规布局规划编号',
  `ma02_toba_prod_trade_type_code` VARCHAR(2)  NOT NULL COMMENT '烟草制品交易业务类型代码',
  `mc04_brand_plan_name`           VARCHAR(32)  DEFAULT NULL COMMENT '品规布局规划名称',
  `mc04_brand_plan_version`        VARCHAR(32)  DEFAULT NULL COMMENT '品规布局规划版本',
  `mc04_is_lastest_version`       CHAR(1)     DEFAULT NULL COMMENT '最新版本标识',
  `za_occurrence_year`              VARCHAR(4)   DEFAULT NULL COMMENT '业务年份',
  `mc04_brand_plan_begin_year`     VARCHAR(8)   DEFAULT NULL COMMENT '品规布局规划开始年份',
  `mc04_brand_plan_end_year`       VARCHAR(8)   DEFAULT NULL COMMENT '品规布局规划结束年份',
  `mc04_brand_plan_phase`           VARCHAR(10)  NOT NULL COMMENT '阶段 REPORT:销区提报 FORMULATE:品牌部编制',
  `mc04_brand_plan_status`         CHAR(2)     NOT NULL COMMENT '状态 00:待填报 01:保存 02:待审核 03:驳回 04:已审核',
  `mc04_brand_plan_feedback_opinion` VARCHAR(500) DEFAULT NULL COMMENT '驳回意见',
  `mc04_org_type_kind`             VARCHAR(8)  NOT NULL COMMENT '组织分类类别 QG:全国 01:省 02:市',
  `mc04_org_type_code`             VARCHAR(32) NOT NULL COMMENT '组织分类编码',
  `mc04_org_type_name`             VARCHAR(32)  DEFAULT NULL COMMENT '组织分类名称',
  `icom_code`                       VARCHAR(32)  DEFAULT NULL COMMENT '工业公司code',
  `create_id`                       VARCHAR(32)  DEFAULT NULL COMMENT '创建人ID',
  `create_name`                     VARCHAR(64)  DEFAULT NULL COMMENT '创建人名称',
  `create_time`                     DATETIME     DEFAULT NULL COMMENT '创建时间',
  `update_id`                       VARCHAR(32)  DEFAULT NULL COMMENT '修改人ID',
  `update_name`                     VARCHAR(64)  DEFAULT NULL COMMENT '修改人名称',
  `update_time`                     DATETIME     DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`mc04_brand_plan_id`),
  KEY `idx_occurrence_year` (`za_occurrence_year`),
  KEY `idx_phase` (`mc04_brand_plan_phase`),
  KEY `idx_status` (`mc04_brand_plan_status`),
  KEY `idx_org_code` (`mc04_org_type_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='年度品规布局规划信息';

-- ----------------------------
-- 3. 年度品规布局规划明细表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_item;
CREATE TABLE mc04_ism_brand_plan_item (
  `mc04_brand_plan_item_id`        VARCHAR(32)  NOT NULL COMMENT '年度品规布局规划明细编号',
  `mc04_brand_plan_id`             VARCHAR(32)  NOT NULL COMMENT '年度品规布局规划编号',
  `brand_plan_year`                VARCHAR(4)   DEFAULT NULL COMMENT '规划年份',
  `ac_cgt_carton_code`             VARCHAR(32)  NOT NULL COMMENT '卷烟代码（条）',
  `ac_cgt_name`                     VARCHAR(32)  DEFAULT NULL COMMENT '卷烟名称',
  `mc04_cgt_brand_plan_report_qty` DECIMAL(18,6) DEFAULT NULL COMMENT '年度品规布局规划提报量（万支）',
  `mc04_brand_item_formulate_status` CHAR(2)  NOT NULL COMMENT '年度品规布局规划明细编制状态',
  `mc04_cgt_brand_plan_sale_qty`   DECIMAL(18,6) DEFAULT NULL COMMENT '年度品规布局规划量（万支）',
  `mc04_brand_item_feedback_status` CHAR(2)   NOT NULL COMMENT '年度品规布局规划明细反馈状态',
  `mc04_cgt_brand_plan_feedback_qty` DECIMAL(18,6) DEFAULT NULL COMMENT '年度品规布局规划反馈量（万支）',
  `mc04_cgt_brand_plan_feedback_opinion` VARCHAR(500) DEFAULT NULL COMMENT '年度品规布局规划反馈意见',
  `icom_code`                       VARCHAR(32)  DEFAULT NULL COMMENT '工业公司code',
  `create_id`                       VARCHAR(32)  DEFAULT NULL COMMENT '创建人ID',
  `create_name`                     VARCHAR(64)  DEFAULT NULL COMMENT '创建人名称',
  `create_time`                     DATETIME     DEFAULT NULL COMMENT '创建时间',
  `update_id`                       VARCHAR(32)  DEFAULT NULL COMMENT '修改人ID',
  `update_name`                     VARCHAR(64)  DEFAULT NULL COMMENT '修改人名称',
  `update_time`                     DATETIME     DEFAULT NULL COMMENT '修改时间',
  PRIMARY KEY (`mc04_brand_plan_item_id`),
  KEY `idx_plan_id` (`mc04_brand_plan_id`),
  KEY `idx_brand_plan_year` (`brand_plan_year`),
  KEY `idx_carton_code` (`ac_cgt_carton_code`),
  CONSTRAINT `fk_plan_item_plan` FOREIGN KEY (`mc04_brand_plan_id`)
    REFERENCES `mc04_ism_brand_plan`(`mc04_brand_plan_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci ROW_FORMAT=DYNAMIC COMMENT='年度品规布局规划明细信息';

-- ----------------------------
-- 4. 历史参考销量表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_history;
CREATE TABLE mc04_ism_brand_plan_history (
  `id`                              BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  `za_occurrence_year`              VARCHAR(4)  DEFAULT NULL COMMENT '业务年份',
  `mc04_org_type_code`              VARCHAR(32) DEFAULT NULL COMMENT '组织编码(地市编码)',
  `ac_cgt_carton_code`              VARCHAR(32) DEFAULT NULL COMMENT '卷烟条码',
  `ac_cgt_name`                     VARCHAR(128) DEFAULT NULL COMMENT '卷烟名称',
  `mc04_sales_qty`                  DECIMAL(18,6) DEFAULT NULL COMMENT '年度销量(万支)',
  `create_time`                     DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  KEY `idx_year` (`za_occurrence_year`),
  KEY `idx_org_carton` (`mc04_org_type_code`, `ac_cgt_carton_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='历史参考销量表';
