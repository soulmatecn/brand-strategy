package com.loong.modules.brand.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.service.IBrandPlanAuditService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/brand-strategy/brand-plan-audit")
public class BrandPlanAuditController {

    @Autowired
    private IBrandPlanAuditService auditService;

    @GetMapping("/list")
    public IPage<BrandPlan> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String zaOccurrenceYear,
            @RequestParam(required = false) String mc04OrgTypeCode) {
        Page<BrandPlan> page = new Page<>(current, size);
        Map<String, Object> params = new java.util.HashMap<>();
        if (zaOccurrenceYear != null) params.put("zaOccurrenceYear", zaOccurrenceYear);
        if (mc04OrgTypeCode != null) params.put("mc04OrgTypeCode", mc04OrgTypeCode);
        return auditService.listPendingAuditPlans(page, params);
    }

    @PostMapping("/approve")
    public boolean approve(@RequestBody Map<String, String> params) {
        String planId = params.get("planId");
        String auditorName = params.getOrDefault("auditorName", "总监");
        String opinion = params.getOrDefault("opinion", "");
        return auditService.approve(planId, auditorName, opinion);
    }

    @PostMapping("/reject")
    public boolean reject(@RequestBody Map<String, String> params) {
        String planId = params.get("planId");
        String auditorName = params.getOrDefault("auditorName", "总监");
        String opinion = params.get("opinion");
        return auditService.reject(planId, auditorName, opinion);
    }
}
