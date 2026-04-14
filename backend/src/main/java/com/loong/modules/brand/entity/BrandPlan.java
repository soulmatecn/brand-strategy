package com.loong.modules.brand.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 年度品规布局规划主表
 */
@Data
@TableName("mc04_ism_brand_plan")
public class BrandPlan implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 年度品规布局规划编号 */
    @TableId("mc04_brand_plan_id")
    private String mc04BrandPlanId;

    /** 烟草制品交易业务类型代码 */
    @TableField("ma02_toba_prod_trade_type_code")
    private String ma02TobaProdTradeTypeCode;

    /** 品规布局规划名称 */
    @TableField("mc04_brand_plan_name")
    private String mc04BrandPlanName;

    /** 品规布局规划版本 */
    @TableField("mc04_brand_plan_version")
    private String mc04BrandPlanVersion;

    /** 最新版本标识 */
    @TableField("mc04_is_lastest_version")
    private String mc04IsLastestVersion;

    /** 业务年份 */
    @TableField("za_occurrence_year")
    private String zaOccurrenceYear;

    /** 品规布局规划开始年份 */
    @TableField("mc04_brand_plan_begin_year")
    private String mc04BrandPlanBeginYear;

    /** 品规布局规划结束年份 */
    @TableField("mc04_brand_plan_end_year")
    private String mc04BrandPlanEndYear;

    /** 阶段 REPORT:销区提报 FORMULATE:品牌部编制 */
    @TableField("mc04_brand_plan_phase")
    private String mc04BrandPlanPhase;

    /** 状态 00:待填报 01:保存 02:待审核 03:驳回 04:已审核 */
    @TableField("mc04_brand_plan_status")
    private String mc04BrandPlanStatus;

    /** 驳回意见 */
    @TableField("mc04_brand_plan_feedback_opinion")
    private String mc04BrandPlanFeedbackOpinion;

    /** 组织分类类别 QG:全国 01:省 02:市 */
    @TableField("mc04_org_type_kind")
    private String mc04OrgTypeKind;

    /** 组织分类编码 */
    @TableField("mc04_org_type_code")
    private String mc04OrgTypeCode;

    /** 组织分类名称 */
    @TableField("mc04_org_type_name")
    private String mc04OrgTypeName;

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
