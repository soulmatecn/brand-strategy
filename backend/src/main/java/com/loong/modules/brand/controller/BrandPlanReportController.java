package com.loong.modules.brand.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.entity.BrandPlanItem;
import com.loong.modules.brand.service.IBrandPlanReportService;
import com.loong.modules.brand.vo.BrandPlanDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/brand-strategy/brand-plan-report")
public class BrandPlanReportController {

    @Autowired
    private IBrandPlanReportService reportService;

    @GetMapping("/list")
    public IPage<BrandPlan> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String zaOccurrenceYear,
            @RequestParam(required = false) String mc04OrgTypeCode,
            @RequestParam(required = false) String mc04BrandPlanStatus) {
        Page<BrandPlan> page = new Page<>(current, size);
        Map<String, Object> params = new java.util.HashMap<>();
        if (zaOccurrenceYear != null) params.put("zaOccurrenceYear", zaOccurrenceYear);
        if (mc04OrgTypeCode != null) params.put("mc04OrgTypeCode", mc04OrgTypeCode);
        if (mc04BrandPlanStatus != null) params.put("mc04BrandPlanStatus", mc04BrandPlanStatus);
        return reportService.listReportPlans(page, params);
    }

    @PostMapping("/create")
    public BrandPlan create(@RequestBody BrandPlan plan) {
        return reportService.createReportPlan(plan);
    }

    @GetMapping("/detail/{planId}")
    public BrandPlanDetailVO detail(@PathVariable String planId) {
        return reportService.getReportDetail(planId);
    }

    @PostMapping("/save-items")
    public boolean saveItems(@RequestBody Map<String, Object> params) {
        String planId = (String) params.get("planId");
        @SuppressWarnings("unchecked")
        List<BrandPlanItem> items = (List<BrandPlanItem>) params.get("items");
        return reportService.saveReportItems(planId, items);
    }

    @PostMapping("/submit/{planId}")
    public boolean submit(@PathVariable String planId) {
        return reportService.submitReport(planId);
    }

    @PostMapping("/recall/{planId}")
    public boolean recall(@PathVariable String planId) {
        return reportService.recallReport(planId);
    }

    @DeleteMapping("/remove/{planId}")
    public boolean remove(@PathVariable String planId) {
        return reportService.removeReport(planId);
    }
}
