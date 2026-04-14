package com.loong.modules.brand.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 历史参考销量表
 */
@Data
@TableName("mc04_ism_brand_plan_history")
public class BrandPlanHistory implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键 */
    @TableId("id")
    private Long id;

    /** 业务年份 */
    @TableField("za_occurrence_year")
    private String zaOccurrenceYear;

    /** 组织编码(地市编码) */
    @TableField("mc04_org_type_code")
    private String mc04OrgTypeCode;

    /** 卷烟条码 */
    @TableField("ac_cgt_carton_code")
    private String acCgtCartonCode;

    /** 卷烟名称 */
    @TableField("ac_cgt_name")
    private String acCgtName;

    /** 年度销量(万支) */
    @TableField("mc04_sales_qty")
    private BigDecimal mc04SalesQty;

    /** 创建时间 */
    @TableField("create_time")
    private LocalDateTime createTime;
}
