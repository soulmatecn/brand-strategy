package com.loong.modules.brand.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.loong.modules.brand.entity.ProductExtend;
import com.loong.modules.brand.mapper.ProductExtendMapper;
import com.loong.modules.brand.mock.MockProductService;
import com.loong.modules.brand.service.IProductExtendService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductExtendServiceImpl extends ServiceImpl<ProductExtendMapper, ProductExtend>
    implements IProductExtendService {

    @Autowired
    private MockProductService mockProductService;

    @Override
    public List<ProductExtend> getFullProductList() {
        // 在销品规来自Mock
        List<ProductExtend> onSaleList = mockProductService.getOnSaleProducts();
        // 规划品规来自数据库
        List<ProductExtend> planList = this.list(
            new LambdaQueryWrapper<ProductExtend>()
                .eq(ProductExtend::getAcCgtIsPlanFlag, "1")
        );
        // 合并
        List<ProductExtend> fullList = new ArrayList<>(onSaleList);
        fullList.addAll(planList);
        return fullList;
    }

    @Override
    @Transactional
    public boolean savePlanProduct(ProductExtend product) {
        // 只能是规划烟
        product.setAcCgtIsPlanFlag("1");
        product.setAcCgtOnSaleFlag("0");
        // 生成临时条码
        if (product.getAcCgtCartonCode() == null || product.getAcCgtCartonCode().isEmpty()) {
            product.setAcCgtCartonCode("LS" + System.currentTimeMillis());
        }
        product.setProductId(UUID.randomUUID().toString().replace("-", ""));
        product.setCreateTime(LocalDateTime.now());
        return this.save(product);
    }

    @Override
    @Transactional
    public boolean updateProduct(ProductExtend product) {
        product.setUpdateTime(LocalDateTime.now());
        return this.updateById(product);
    }

    @Override
    @Transactional
    public boolean removePlanProduct(String productId) {
        ProductExtend product = this.getById(productId);
        if (product == null) {
            return false;
        }
        // 只有规划烟可删除
        if (!"1".equals(product.getAcCgtIsPlanFlag())) {
            throw new RuntimeException("在销品规不可删除");
        }
        return this.removeById(productId);
    }

    @Override
    public boolean hasInPlan(String cartonCode) {
        return this.baseMapper.countByCartonCode(cartonCode) > 0;
    }
}
