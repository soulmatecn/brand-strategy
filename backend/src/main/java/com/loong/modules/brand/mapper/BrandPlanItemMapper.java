package com.loong.modules.brand.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.loong.modules.brand.entity.BrandPlanItem;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BrandPlanItemMapper extends BaseMapper<BrandPlanItem> {

    /**
     * 根据规划ID查询明细
     */
    List<BrandPlanItem> selectByPlanId(@Param("mc04BrandPlanId") String mc04BrandPlanId);

    /**
     * 根据品规条码查询是否已参与规划
     */
    int countByCartonCode(@Param("acCgtCartonCode") String acCgtCartonCode);

    /**
     * 批量保存明细
     */
    int batchInsert(@Param("list") List<BrandPlanItem> items);

    /**
     * 查询某品规在某省的汇总提报量（用于品牌部参考）
     */
    List<BrandPlanItem> selectProvinceSummaryByYear(@Param("zaOccurrenceYear") String zaOccurrenceYear,
                                                     @Param("icomCode") String icomCode,
                                                     @Param("brandPlanYear") String brandPlanYear);
}
