package com.loong.modules.brand.vo;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 历史销量VO
 */
@Data
public class BrandPlanHistoryVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String acCgtCartonCode;
    private String acCgtName;
    private BigDecimal mc04SalesQty;
}
