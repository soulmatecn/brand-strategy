package com.loong.modules.brand.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.loong.modules.brand.entity.BrandPlan;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BrandPlanMapper extends BaseMapper<BrandPlan> {

    /**
     * 查询某省的省级汇总数据（品牌部编制参考用）
     * 汇总所有地市的提报数据
     */
    List<BrandPlan> selectProvinceSummary(@Param("zaOccurrenceYear") String zaOccurrenceYear,
                                          @Param("icomCode") String icomCode);

    /**
     * 查询某地市的所有版本
     */
    List<BrandPlan> selectCityVersions(@Param("mc04OrgTypeCode") String mc04OrgTypeCode,
                                        @Param("zaOccurrenceYear") String zaOccurrenceYear,
                                        @Param("phase") String phase);
}
