package com.loong.modules.brand.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.loong.modules.brand.entity.BrandPlanHistory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface BrandPlanHistoryMapper extends BaseMapper<BrandPlanHistory> {

    /**
     * 查询某地市某品规的历史销量
     */
    List<BrandPlanHistory> selectHistoryByOrgAndProduct(@Param("mc04OrgTypeCode") String mc04OrgTypeCode,
                                                        @Param("acCgtCartonCode") String acCgtCartonCode);

    /**
     * 查询某地市某年份的历史参考（前N年）
     */
    List<BrandPlanHistory> selectHistoryByYear(@Param("mc04OrgTypeCode") String mc04OrgTypeCode,
                                               @Param("year") String year);
}
