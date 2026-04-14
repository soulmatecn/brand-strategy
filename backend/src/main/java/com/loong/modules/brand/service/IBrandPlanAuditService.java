package com.loong.modules.brand.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.loong.modules.brand.entity.BrandPlan;
import java.util.Map;

public interface IBrandPlanAuditService extends IService<BrandPlan> {

    /**
     * 待审批列表（status=02）
     */
    IPage<BrandPlan> listPendingAuditPlans(IPage<BrandPlan> page, Map<String, Object> params);

    /**
     * 审批通过（02→04）
     */
    boolean approve(String planId, String auditorName, String opinion);

    /**
     * 审批驳回（02→03）
     */
    boolean reject(String planId, String auditorName, String opinion);
}
