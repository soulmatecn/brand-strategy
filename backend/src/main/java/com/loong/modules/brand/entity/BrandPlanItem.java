package com.loong.modules.brand.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 年度品规布局规划明细表
 * 一年一行设计
 */
@Data
@TableName("mc04_ism_brand_plan_item")
public class BrandPlanItem implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 年度品规布局规划明细编号 */
    @TableId("mc04_brand_plan_item_id")
    private String mc04BrandPlanItemId;

    /** 年度品规布局规划编号 */
    @TableField("mc04_brand_plan_id")
    private String mc04BrandPlanId;

    /** 规划年份 */
    @TableField("brand_plan_year")
    private String brandPlanYear;

    /** 卷烟代码（条） */
    @TableField("ac_cgt_carton_code")
    private String acCgtCartonCode;

    /** 卷烟名称 */
    @TableField("ac_cgt_name")
    private String acCgtName;

    /** 年度品规布局规划提报量（万支） */
    @TableField("mc04_cgt_brand_plan_report_qty")
    private BigDecimal mc04CgtBrandPlanReportQty;

    /** 年度品规布局规划明细编制状态 */
    @TableField("mc04_brand_item_formulate_status")
    private String mc04BrandItemFormulateStatus;

    /** 年度品规布局规划量（万支） */
    @TableField("mc04_cgt_brand_plan_sale_qty")
    private BigDecimal mc04CgtBrandPlanSaleQty;

    /** 年度品规布局规划明细反馈状态 */
    @TableField("mc04_brand_item_feedback_status")
    private String mc04BrandItemFeedbackStatus;

    /** 年度品规布局规划反馈量（万支） */
    @TableField("mc04_cgt_brand_plan_feedback_qty")
    private BigDecimal mc04CgtBrandPlanFeedbackQty;

    /** 年度品规布局规划反馈意见 */
    @TableField("mc04_cgt_brand_plan_feedback_opinion")
    private String mc04CgtBrandPlanFeedbackOpinion;

    /** 工业公司code */
    @TableField("icom_code")
    private String icomCode;

    /** 创建人ID */
    @TableField("create_id")
    private String createId;

    /** 创建人名称 */
    @TableField("create_name")
    private String createName;

    /** 创建时间 */
    @TableField("create_time")
    private LocalDateTime createTime;

    /** 修改人ID */
    @TableField("update_id")
    private String updateId;

    /** 修改人名称 */
    @TableField("update_name")
    private String updateName;

    /** 修改时间 */
    @TableField("update_time")
    private LocalDateTime updateTime;
}
