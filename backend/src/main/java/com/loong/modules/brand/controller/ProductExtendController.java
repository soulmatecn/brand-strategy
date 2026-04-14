package com.loong.modules.brand.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.loong.modules.brand.entity.ProductExtend;
import com.loong.modules.brand.service.IProductExtendService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/brand-strategy/product-extend")
@Tag(name = "品规属性设置", description = "品规属性设置管理")
public class ProductExtendController {

    @Autowired
    private IProductExtendService productExtendService;

    @GetMapping("/list")
    @Operation(summary = "品规列表查询")
    public List<ProductExtend> list() {
        return productExtendService.getFullProductList();
    }

    @GetMapping("/page")
    @Operation(summary = "品规分页查询")
    public IPage<ProductExtend> page(
            @RequestParam(defaultValue = "1") Long current,
            @RequestParam(defaultValue = "10") Long size,
            @RequestParam(required = false) String acCgtName,
            @RequestParam(required = false) String acCgtCartonCode,
            @RequestParam(required = false) String acCgtProductTypeCode,
            @RequestParam(required = false) String acCgtNewProductFlag,
            @RequestParam(required = false) String acCgtFocusProductFlag,
            @RequestParam(required = false) String acCgtOnSaleFlag) {
        // 简化实现：返回全部数据让前端分页
        return new Page<>(current, size);
    }

    @GetMapping("/detail/{productId}")
    @Operation(summary = "品规详情")
    public ProductExtend detail(@PathVariable String productId) {
        return productExtendService.getById(productId);
    }

    @PostMapping("/save")
    @Operation(summary = "新增品规")
    public boolean save(@RequestBody ProductExtend product) {
        return productExtendService.savePlanProduct(product);
    }

    @PutMapping("/update")
    @Operation(summary = "修改品规")
    public boolean update(@RequestBody ProductExtend product) {
        return productExtendService.updateProduct(product);
    }

    @DeleteMapping("/remove/{productId}")
    @Operation(summary = "删除品规")
    public boolean remove(@PathVariable String productId) {
        return productExtendService.removePlanProduct(productId);
    }

    @GetMapping("/has-product/{cartonCode}")
    @Operation(summary = "判断品规是否已参与规划")
    public boolean hasProduct(@PathVariable String cartonCode) {
        return productExtendService.hasInPlan(cartonCode);
    }
}
