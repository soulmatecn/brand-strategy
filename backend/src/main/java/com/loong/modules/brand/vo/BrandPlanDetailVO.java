package com.loong.modules.brand.vo;

import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 品牌规划明细VO
 * 按年份组装数据返回
 */
@Data
public class BrandPlanDetailVO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 规划主表信息 */
    private String mc04BrandPlanId;
    private String mc04BrandPlanName;
    private String zaOccurrenceYear;
    private String mc04BrandPlanBeginYear;
    private String mc04BrandPlanEndYear;
    private String mc04BrandPlanStatus;
    private String mc04BrandPlanPhase;
    private String mc04OrgTypeCode;
    private String mc04OrgTypeName;

    /**
     * 规划明细，按年份分组
     * key: brandPlanYear (如 "2026","2027","2028","2029","2030")
     * value: 该年份下的品规明细列表
     */
    private Map<String, List<BrandPlanItemVO>> itemsByYear;

    /**
     * 历史参考数据
     * key: brandPlanYear (如 "2023","2024","2025")
     * value: 该年份下的品规历史销量
     */
    private Map<String, List<BrandPlanHistoryVO>> historyByYear;
}
