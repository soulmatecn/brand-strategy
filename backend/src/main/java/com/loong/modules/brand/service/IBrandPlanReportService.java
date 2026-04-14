package com.loong.modules.brand.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.vo.BrandPlanDetailVO;
import com.loong.modules.brand.entity.BrandPlanItem;
import java.util.List;
import java.util.Map;

public interface IBrandPlanReportService extends IService<BrandPlan> {

    /**
     * 销区提报列表查询
     */
    IPage<BrandPlan> listReportPlans(IPage<BrandPlan> page, Map<String, Object> params);

    /**
     * 创建新的销区提报
     */
    BrandPlan createReportPlan(BrandPlan plan);

    /**
     * 获取提报明细（含历史参考）
     */
    BrandPlanDetailVO getReportDetail(String planId);

    /**
     * 保存提报明细
     */
    boolean saveReportItems(String planId, List<BrandPlanItem> items);

    /**
     * 提交提报（01保存→02待审核）
     */
    boolean submitReport(String planId);

    /**
     * 撤回提报（02→01）
     */
    boolean recallReport(String planId);

    /**
     * 删除提报
     */
    boolean removeReport(String planId);
}
