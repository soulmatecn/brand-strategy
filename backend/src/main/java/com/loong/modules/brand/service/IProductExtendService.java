package com.loong.modules.brand.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.loong.modules.brand.entity.ProductExtend;
import java.util.List;

public interface IProductExtendService extends IService<ProductExtend> {

    /**
     * 获取品规完整列表（在销+规划）
     * 在销品规来自Mock，规划品规来自数据库
     */
    List<ProductExtend> getFullProductList();

    /**
     * 新增品规（仅限规划烟）
     */
    boolean savePlanProduct(ProductExtend product);

    /**
     * 修改品规
     */
    boolean updateProduct(ProductExtend product);

    /**
     * 删除品规（仅限规划烟，且未参与规划）
     */
    boolean removePlanProduct(String productId);

    /**
     * 判断品规是否已参与规划
     */
    boolean hasInPlan(String cartonCode);
}
