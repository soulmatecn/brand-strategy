package com.loong.modules.brand.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.entity.BrandPlanItem;
import com.loong.modules.brand.vo.BrandPlanDetailVO;
import java.util.List;
import java.util.Map;

public interface IBrandPlanService extends IService<BrandPlan> {

    /**
     * 品牌部编制列表查询
     */
    IPage<BrandPlan> listBrandPlans(IPage<BrandPlan> page, Map<String, Object> params);

    /**
     * 创建新的品牌部规划
     */
    BrandPlan createBrandPlan(BrandPlan plan);

    /**
     * 获取编制明细（含省级参考数据）
     */
    BrandPlanDetailVO getBrandPlanDetail(String planId);

    /**
     * 保存编制明细
     */
    boolean saveBrandPlanItems(String planId, List<BrandPlanItem> items);

    /**
     * 提交规划
     */
    boolean submitBrandPlan(String planId);

    /**
     * 删除规划
     */
    boolean removeBrandPlan(String planId);
}
