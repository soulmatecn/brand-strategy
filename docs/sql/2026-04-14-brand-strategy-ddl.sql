-- =========================================
-- 品牌战略模块第一期 DDL
-- 数据库: loong_brand
-- 生成时间: 2026-04-14
-- =========================================

CREATE DATABASE IF NOT EXISTS loong_brand DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE loong_brand;

-- ----------------------------
-- 1. 品规属性设置表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_product;
CREATE TABLE mc04_ism_brand_plan_product (
  id                BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  ac_cgt_carton_code    VARCHAR(50)  DEFAULT NULL COMMENT '卷烟条码',
  ac_cgt_name           VARCHAR(100) DEFAULT NULL COMMENT '卷烟名称',
  ac_cgt_price_segment_name VARCHAR(50)  DEFAULT NULL COMMENT '价位段',
  ac_cgt_medium_brance_flag VARCHAR(10) DEFAULT NULL COMMENT '是否中支(Y/N)',
  ac_cgt_tiny_flag      VARCHAR(10) DEFAULT NULL COMMENT '是否细支(Y/N)',
  ac_cgt_tar_val        DECIMAL(5,2) DEFAULT NULL COMMENT '焦油含量',
  ac_cgt_tax_allot_price DECIMAL(12,2) DEFAULT NULL COMMENT '调拨价(标准条)',
  ac_cgt_trade_price    DECIMAL(12,2) DEFAULT NULL COMMENT '批发价(标准条)',
  ac_cgt_product_type_code VARCHAR(20) DEFAULT NULL COMMENT '品规类型(IS_MA_PRODUCT_TYPE字典)',
  ac_cgt_new_product_flag VARCHAR(10) DEFAULT NULL COMMENT '是否新品(Y/N)',
  ac_cgt_focus_product_flag VARCHAR(10) DEFAULT NULL COMMENT '是否关注品规(Y/N)',
  ac_cgt_on_sale_flag   VARCHAR(10) DEFAULT NULL COMMENT '是否在销(Y/N)',
  za_occurrence_year    INT DEFAULT NULL COMMENT '规划年度',
  mc04_org_type_code    VARCHAR(50) DEFAULT NULL COMMENT '组织编码(地市编码)',
  create_time           DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time           DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_carton_code (ac_cgt_carton_code),
  INDEX idx_occurrence_year (za_occurrence_year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='品规属性设置表';

-- ----------------------------
-- 2. 销量规划主表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan;
CREATE TABLE mc04_ism_brand_plan (
  id                    BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  mc04_brand_plan_name  VARCHAR(200) DEFAULT NULL COMMENT '规划名称',
  za_occurrence_year    INT DEFAULT NULL COMMENT '规划起始年份',
  mc04_brand_plan_begin_year INT DEFAULT NULL COMMENT '起始年份',
  mc04_brand_plan_end_year   INT DEFAULT NULL COMMENT '截止年份',
  mc04_org_type_code    VARCHAR(50) DEFAULT NULL COMMENT '组织编码(地市编码)',
  mc04_org_type_name    VARCHAR(100) DEFAULT NULL COMMENT '组织名称(地市名称)',
  mc04_brand_plan_status VARCHAR(20) DEFAULT NULL COMMENT '状态(待填报/保存/待区域审核/区域驳回/区域已审核)',
  mc04_plan_type        VARCHAR(20) DEFAULT NULL COMMENT '规划类型(REPORT-销区提报/BRAND-品牌部编制)',
  mc04_version          INT DEFAULT 1 COMMENT '版本号',
  mc04_parent_plan_id   BIGINT DEFAULT NULL COMMENT '关联的销区规划ID(品牌部编制时关联)',
  audit_opinion         VARCHAR(500) DEFAULT NULL COMMENT '审核意见',
  create_name           VARCHAR(50) DEFAULT NULL COMMENT '创建人',
  create_time           DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time           DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_occurrence_year (za_occurrence_year),
  INDEX idx_org_code (mc04_org_type_code),
  INDEX idx_status (mc04_brand_plan_status),
  INDEX idx_plan_type (mc04_plan_type)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='销量规划主表';

-- ----------------------------
-- 3. 销量规划明细表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_item;
CREATE TABLE mc04_ism_brand_plan_item (
  id                            BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  mc04_brand_plan_id            BIGINT NOT NULL COMMENT '规划主表ID',
  ac_cgt_carton_code            VARCHAR(50) DEFAULT NULL COMMENT '卷烟条码',
  ac_cgt_name                   VARCHAR(100) DEFAULT NULL COMMENT '卷烟名称',
  mc04_cgt_brand_plan_report_qty   DECIMAL(12,2) DEFAULT NULL COMMENT '规划销量(N年)',
  mc04_cgt_brand_plan_report_qty_n1 DECIMAL(12,2) DEFAULT NULL COMMENT '规划销量(N+1年)',
  mc04_cgt_brand_plan_report_qty_n2 DECIMAL(12,2) DEFAULT NULL COMMENT '规划销量(N+2年)',
  mc04_cgt_brand_plan_report_qty_n3 DECIMAL(12,2) DEFAULT NULL COMMENT '规划销量(N+3年)',
  mc04_cgt_brand_plan_report_qty_n4 DECIMAL(12,2) DEFAULT NULL COMMENT '规划销量(N+4年)',
  create_time                   DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  update_time                   DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  INDEX idx_plan_id (mc04_brand_plan_id),
  INDEX idx_carton_code (ac_cgt_carton_code),
  CONSTRAINT fk_plan_item_plan FOREIGN KEY (mc04_brand_plan_id)
    REFERENCES mc04_ism_brand_plan(id) ON DELETE CASCADE
) ENGINE=InnoDB COMMENT='销量规划明细表';

-- ----------------------------
-- 4. 审批记录表
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_audit;
CREATE TABLE mc04_ism_brand_plan_audit (
  id                    BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  mc04_brand_plan_id    BIGINT NOT NULL COMMENT '规划主表ID',
  mc04_audit_status     VARCHAR(20) DEFAULT NULL COMMENT '审批状态(APPROVED-通过/REJECTED-驳回)',
  mc04_audit_opinion    VARCHAR(500) DEFAULT NULL COMMENT '审批意见',
  mc04_auditor_name     VARCHAR(50) DEFAULT NULL COMMENT '审批人',
  mc04_audit_time       DATETIME DEFAULT NULL COMMENT '审批时间',
  create_time           DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_plan_id (mc04_brand_plan_id),
  CONSTRAINT fk_audit_plan FOREIGN KEY (mc04_brand_plan_id)
    REFERENCES mc04_ism_brand_plan(id) ON DELETE CASCADE
) ENGINE=InnoDB COMMENT='审批记录表';

-- ----------------------------
-- 5. 历史参考销量表(模拟数据)
-- ----------------------------
DROP TABLE IF EXISTS mc04_ism_brand_plan_history;
CREATE TABLE mc04_ism_brand_plan_history (
  id                    BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
  za_occurrence_year    INT DEFAULT NULL COMMENT '规划年份',
  mc04_org_type_code    VARCHAR(50) DEFAULT NULL COMMENT '地市编码',
  ac_cgt_carton_code    VARCHAR(50) DEFAULT NULL COMMENT '卷烟条码',
  ac_cgt_name           VARCHAR(100) DEFAULT NULL COMMENT '卷烟名称',
  mc04_sales_qty_n3     DECIMAL(12,2) DEFAULT NULL COMMENT 'N-3年销量',
  mc04_sales_qty_n2     DECIMAL(12,2) DEFAULT NULL COMMENT 'N-2年销量',
  mc04_sales_qty_n1     DECIMAL(12,2) DEFAULT NULL COMMENT 'N-1年销量',
  create_time           DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_year (za_occurrence_year),
  INDEX idx_org_carton (mc04_org_type_code, ac_cgt_carton_code)
) ENGINE=InnoDB COMMENT='历史参考销量表';
