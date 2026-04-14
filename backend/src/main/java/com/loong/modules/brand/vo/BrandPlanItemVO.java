package com.loong.modules.brand.vo;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 规划明细项VO
 */
@Data
public class BrandPlanItemVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String mc04BrandPlanItemId;
    private String mc04BrandPlanId;
    private String brandPlanYear;
    private String acCgtCartonCode;
    private String acCgtName;

    /** 提报量 */
    private BigDecimal mc04CgtBrandPlanReportQty;

    /** 品牌部规划量 */
    private BigDecimal mc04CgtBrandPlanSaleQty;

    /** 明细编制状态 */
    private String mc04BrandItemFormulateStatus;

    /** 反馈状态 */
    private String mc04BrandItemFeedbackStatus;
}
