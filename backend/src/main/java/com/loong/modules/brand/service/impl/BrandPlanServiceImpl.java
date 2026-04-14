package com.loong.modules.brand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.loong.modules.brand.entity.BrandPlan;
import com.loong.modules.brand.entity.BrandPlanItem;
import com.loong.modules.brand.entity.BrandPlanHistory;
import com.loong.modules.brand.mapper.BrandPlanItemMapper;
import com.loong.modules.brand.mapper.BrandPlanMapper;
import com.loong.modules.brand.mapper.BrandPlanHistoryMapper;
import com.loong.modules.brand.service.IBrandPlanService;
import com.loong.modules.brand.vo.BrandPlanDetailVO;
import com.loong.modules.brand.vo.BrandPlanHistoryVO;
import com.loong.modules.brand.vo.BrandPlanItemVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class BrandPlanServiceImpl extends ServiceImpl<BrandPlanMapper, BrandPlan>
    implements IBrandPlanService {

    @Autowired
    private BrandPlanItemMapper itemMapper;

    @Autowired
    private BrandPlanHistoryMapper historyMapper;

    @Override
    public IPage<BrandPlan> listBrandPlans(IPage<BrandPlan> page, Map<String, Object> params) {
        LambdaQueryWrapper<BrandPlan> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(BrandPlan::getMc04BrandPlanPhase, "FORMULATE");
        if (params != null) {
            if (params.get("zaOccurrenceYear") != null) {
                wrapper.eq(BrandPlan::getZaOccurrenceYear, params.get("zaOccurrenceYear"));
            }
            if (params.get("mc04BrandPlanStatus") != null) {
                wrapper.eq(BrandPlan::getMc04BrandPlanStatus, params.get("mc04BrandPlanStatus"));
            }
        }
        wrapper.orderByDesc(BrandPlan::getCreateTime);
        return this.page(page, wrapper);
    }

    @Override
    @Transactional
    public BrandPlan createBrandPlan(BrandPlan plan) {
        plan.setMc04BrandPlanId(UUID.randomUUID().toString().replace("-", ""));
        plan.setMc04BrandPlanPhase("FORMULATE");
        plan.setMc04BrandPlanStatus("00");
        plan.setMc04IsLastestVersion("1");
        plan.setCreateTime(LocalDateTime.now());
        plan.setMc04BrandPlanVersion("V1");
        String name = plan.getZaOccurrenceYear() + "-"
            + plan.getMc04BrandPlanBeginYear() + "~"
            + plan.getMc04BrandPlanEndYear()
            + "品牌五年规划";
        plan.setMc04BrandPlanName(name);
        this.save(plan);
        return plan;
    }

    @Override
    public BrandPlanDetailVO getBrandPlanDetail(String planId) {
        BrandPlan plan = this.getById(planId);
        if (plan == null) {
            return null;
        }
        BrandPlanDetailVO vo = new BrandPlanDetailVO();
        vo.setMc04BrandPlanId(plan.getMc04BrandPlanId());
        vo.setMc04BrandPlanName(plan.getMc04BrandPlanName());
        vo.setZaOccurrenceYear(plan.getZaOccurrenceYear());
        vo.setMc04BrandPlanBeginYear(plan.getMc04BrandPlanBeginYear());
        vo.setMc04BrandPlanEndYear(plan.getMc04BrandPlanEndYear());
        vo.setMc04BrandPlanStatus(plan.getMc04BrandPlanStatus());
        vo.setMc04BrandPlanPhase(plan.getMc04BrandPlanPhase());
        vo.setMc04OrgTypeCode(plan.getMc04OrgTypeCode());
        vo.setMc04OrgTypeName(plan.getMc04OrgTypeName());

        // 明细按年份分组
        List<BrandPlanItem> items = itemMapper.selectByPlanId(planId);
        Map<String, List<BrandPlanItemVO>> itemsByYear = new LinkedHashMap<>();
        for (BrandPlanItem item : items) {
            BrandPlanItemVO itemVo = new BrandPlanItemVO();
            itemVo.setMc04BrandPlanItemId(item.getMc04BrandPlanItemId());
            itemVo.setMc04BrandPlanId(item.getMc04BrandPlanId());
            itemVo.setBrandPlanYear(item.getBrandPlanYear());
            itemVo.setAcCgtCartonCode(item.getAcCgtCartonCode());
            itemVo.setAcCgtName(item.getAcCgtName());
            itemVo.setMc04CgtBrandPlanReportQty(item.getMc04CgtBrandPlanReportQty());
            itemVo.setMc04CgtBrandPlanSaleQty(item.getMc04CgtBrandPlanSaleQty());
            itemVo.setMc04BrandItemFormulateStatus(item.getMc04BrandItemFormulateStatus());
            itemVo.setMc04BrandItemFeedbackStatus(item.getMc04BrandItemFeedbackStatus());
            itemsByYear.computeIfAbsent(item.getBrandPlanYear(), k -> new ArrayList<>()).add(itemVo);
        }
        vo.setItemsByYear(itemsByYear);

        // 省级汇总参考数据（从已审核的销区提报汇总）
        Map<String, List<BrandPlanHistoryVO>> provinceRef = new LinkedHashMap<>();
        String beginYear = plan.getMc04BrandPlanBeginYear();
        if (beginYear != null) {
            int startYear = Integer.parseInt(beginYear);
            for (int i = 0; i < 5; i++) {
                String year = String.valueOf(startYear + i);
                // 汇总该年各省已审核的提报量
                List<BrandPlanItem> summaryItems = itemMapper.selectProvinceSummaryByYear(
                    plan.getZaOccurrenceYear(), plan.getIcomCode(), year);
                List<BrandPlanHistoryVO> refList = new ArrayList<>();
                for (BrandPlanItem si : summaryItems) {
                    BrandPlanHistoryVO refVo = new BrandPlanHistoryVO();
                    refVo.setAcCgtCartonCode(si.getAcCgtCartonCode());
                    refVo.setAcCgtName(si.getAcCgtName());
                    refVo.setMc04SalesQty(si.getMc04CgtBrandPlanReportQty()); // 用提报量作参考
                    refList.add(refVo);
                }
                if (!refList.isEmpty()) {
                    provinceRef.put(year, refList);
                }
            }
        }
        vo.setHistoryByYear(provinceRef);

        return vo;
    }

    @Override
    @Transactional
    public boolean saveBrandPlanItems(String planId, List<BrandPlanItem> items) {
        BrandPlan plan = this.getById(planId);
        if (plan == null) {
            return false;
        }
        String status = plan.getMc04BrandPlanStatus();
        if (!"00".equals(status) && !"01".equals(status)) {
            throw new RuntimeException("当前状态不允许编辑");
        }
        // 删除旧明细
        itemMapper.delete(new LambdaQueryWrapper<BrandPlanItem>()
            .eq(BrandPlanItem::getMc04BrandPlanId, planId));
        // 批量插入
        for (BrandPlanItem item : items) {
            item.setMc04BrandPlanItemId(UUID.randomUUID().toString().replace("-", ""));
            item.setMc04BrandPlanId(planId);
            item.setMc04BrandItemFormulateStatus("00");
            item.setMc04BrandItemFeedbackStatus("00");
            item.setCreateTime(LocalDateTime.now());
        }
        return itemMapper.batchInsert(items) > 0;
    }

    @Override
    @Transactional
    public boolean submitBrandPlan(String planId) {
        BrandPlan plan = this.getById(planId);
        if (plan == null) {
            return false;
        }
        String status = plan.getMc04BrandPlanStatus();
        if (!"00".equals(status) && !"01".equals(status)) {
            throw new RuntimeException("当前状态不允许提交");
        }
        plan.setMc04BrandPlanStatus("04");
        plan.setUpdateTime(LocalDateTime.now());
        return this.updateById(plan);
    }

    @Override
    @Transactional
    public boolean removeBrandPlan(String planId) {
        BrandPlan plan = this.getById(planId);
        if (plan == null) {
            return false;
        }
        String status = plan.getMc04BrandPlanStatus();
        if (!"00".equals(status) && !"01".equals(status)) {
            throw new RuntimeException("当前状态不允许删除");
        }
        return this.removeById(planId);
    }
}
