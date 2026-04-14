package com.loong.modules.brand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.mapper.BrandPlanMapper;
import com.loong.modules.brand.service.IBrandPlanAuditService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class BrandPlanAuditServiceImpl extends ServiceImpl<BrandPlanMapper, BrandPlan>
    implements IBrandPlanAuditService {

    @Override
    public IPage<BrandPlan> listPendingAuditPlans(IPage<BrandPlan> page, Map<String, Object> params) {
        LambdaQueryWrapper<BrandPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BrandPlan::getMc04BrandPlanPhase, "REPORT");
        wrapper.eq(BrandPlan::getMc04BrandPlanStatus, "02"); // 待审核
        if (params != null) {
            if (params.get("zaOccurrenceYear") != null) {
                wrapper.eq(BrandPlan::getZaOccurrenceYear, params.get("zaOccurrenceYear"));
            }
            if (params.get("mc04OrgTypeCode") != null) {
                wrapper.eq(BrandPlan::getMc04OrgTypeCode, params.get("mc04OrgTypeCode"));
            }
        }
        wrapper.orderByDesc(BrandPlan::getCreateTime);
        return this.page(page, wrapper);
    }

    @Override
    @Transactional
    public boolean approve(String planId, String auditorName, String opinion) {
        BrandPlan plan = this.getById(planId);
        if (plan == null) {
            return false;
        }
        if (!"02".equals(plan.getMc04BrandPlanStatus())) {
            throw new RuntimeException("只有待审核状态可审批");
        }
        plan.setMc04BrandPlanStatus("04"); // 已审核
        plan.setMc04BrandPlanFeedbackOpinion(opinion);
        plan.setUpdateId("admin");
        plan.setUpdateName(auditorName);
        plan.setUpdateTime(LocalDateTime.now());
        return this.updateById(plan);
    }

    @Override
    @Transactional
    public boolean reject(String planId, String auditorName, String opinion) {
        BrandPlan plan = this.getById(planId);
        if (plan == null) {
            return false;
        }
        if (!"02".equals(plan.getMc04BrandPlanStatus())) {
            throw new RuntimeException("只有待审核状态可驳回");
        }
        plan.setMc04BrandPlanStatus("03"); // 驳回
        plan.setMc04BrandPlanFeedbackOpinion(opinion);
        plan.setUpdateId("admin");
        plan.setUpdateName(auditorName);
        plan.setUpdateTime(LocalDateTime.now());
        return this.updateById(plan);
    }
}
