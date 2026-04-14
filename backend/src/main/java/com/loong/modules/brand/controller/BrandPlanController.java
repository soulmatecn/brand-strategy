package com.loong.modules.brand.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.entity.BrandPlanItem;
import com.loong.modules.brand.service.IBrandPlanService;
import com.loong.modules.brand.vo.BrandPlanDetailVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/brand-strategy/brand-plan")
public class BrandPlanController {

    @Autowired
    private IBrandPlanService brandPlanService;

    @GetMapping("/list")
    public IPage<BrandPlan> list(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String zaOccurrenceYear,
            @RequestParam(required = false) String mc04BrandPlanStatus) {
        Page<BrandPlan> page = new Page<>(current, size);
        Map<String, Object> params = new java.util.HashMap<>();
        if (zaOccurrenceYear != null) params.put("zaOccurrenceYear", zaOccurrenceYear);
        if (mc04BrandPlanStatus != null) params.put("mc04BrandPlanStatus", mc04BrandPlanStatus);
        return brandPlanService.listBrandPlans(page, params);
    }

    @PostMapping("/create")
    public BrandPlan create(@RequestBody BrandPlan plan) {
        return brandPlanService.createBrandPlan(plan);
    }

    @GetMapping("/detail/{planId}")
    public BrandPlanDetailVO detail(@PathVariable String planId) {
        return brandPlanService.getBrandPlanDetail(planId);
    }

    @PostMapping("/save-items")
    public boolean saveItems(@RequestBody Map<String, Object> params) {
        String planId = (String) params.get("planId");
        @SuppressWarnings("unchecked")
        List<BrandPlanItem> items = (List<BrandPlanItem>) params.get("items");
        return brandPlanService.saveBrandPlanItems(planId, items);
    }

    @PostMapping("/submit/{planId}")
    public boolean submit(@PathVariable String planId) {
        return brandPlanService.submitBrandPlan(planId);
    }

    @DeleteMapping("/remove/{planId}")
    public boolean remove(@PathVariable String planId) {
        return brandPlanService.removeBrandPlan(planId);
    }
}
