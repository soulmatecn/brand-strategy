package com.loong.modules.brand.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.loong.modules.brand.entity.ProductExtend;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ProductExtendMapper extends BaseMapper<ProductExtend> {

    /**
     * 查询在销品规（排除规划烟）
     */
    List<ProductExtend> selectOnSaleList();

    /**
     * 查询规划品规
     */
    List<ProductExtend> selectPlanList();

    /**
     * 根据箱码统计数量
     */
    int countByCartonCode(@Param("cartonCode") String cartonCode);
}
