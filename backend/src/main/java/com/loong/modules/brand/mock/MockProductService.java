package com.loong.modules.brand.mock;

import com.loong.modules.brand.entity.ProductExtend;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * 商品中心模拟服务
 * 商品中心对接前，模拟返回在销品规数据
 */
@Component
public class MockProductService {

    /**
     * 获取在销品规列表
     * 模拟商品中心返回的数据
     */
    public List<ProductExtend> getOnSaleProducts() {
        List<ProductExtend> list = new ArrayList<>();

        ProductExtend p1 = new ProductExtend();
        p1.setProductId("P001");
        p1.setAcCgtCartonCode("6901028000102");
        p1.setAcCgtName("黄鹤楼(软蓝)");
        p1.setAcCgtPriceSegmentCode("P01");
        p1.setAcCgtPriceSegmentName("11-15元");
        p1.setAcCgtBrandCode("B01");
        p1.setAcCgtBrandName("黄鹤楼");
        p1.setAcCgtTaxAllotPrice(new BigDecimal("55.000000"));
        p1.setAcCgtTradePrice(new BigDecimal("72.000000"));
        p1.setAcCgtMediumBranceFlag("0");
        p1.setAcCgtTinyFlag("0");
        p1.setAcCgtTarVal(new BigDecimal("10.0"));
        p1.setAcCgtOnSaleFlag("1");
        p1.setAcCgtIsPlanFlag("0");
        p1.setAcCgtProductSeq(1);
        list.add(p1);

        ProductExtend p2 = new ProductExtend();
        p2.setProductId("P002");
        p2.setAcCgtCartonCode("6901028000103");
        p2.setAcCgtName("黄鹤楼(硬雅)");
        p2.setAcCgtPriceSegmentCode("P02");
        p2.setAcCgtPriceSegmentName("16-20元");
        p2.setAcCgtBrandCode("B01");
        p2.setAcCgtBrandName("黄鹤楼");
        p2.setAcCgtTaxAllotPrice(new BigDecimal("75.000000"));
        p2.setAcCgtTradePrice(new BigDecimal("98.000000"));
        p2.setAcCgtMediumBranceFlag("1");
        p2.setAcCgtTinyFlag("0");
        p2.setAcCgtTarVal(new BigDecimal("8.0"));
        p2.setAcCgtOnSaleFlag("1");
        p2.setAcCgtIsPlanFlag("0");
        p2.setAcCgtProductSeq(2);
        list.add(p2);

        ProductExtend p3 = new ProductExtend();
        p3.setProductId("P003");
        p3.setAcCgtCartonCode("6901028000104");
        p3.setAcCgtName("黄鹤楼(软珍品)");
        p3.setAcCgtPriceSegmentCode("P03");
        p3.setAcCgtPriceSegmentName("30-50元");
        p3.setAcCgtBrandCode("B01");
        p3.setAcCgtBrandName("黄鹤楼");
        p3.setAcCgtTaxAllotPrice(new BigDecimal("180.000000"));
        p3.setAcCgtTradePrice(new BigDecimal("240.000000"));
        p3.setAcCgtMediumBranceFlag("0");
        p3.setAcCgtTinyFlag("0");
        p3.setAcCgtTarVal(new BigDecimal("12.0"));
        p3.setAcCgtOnSaleFlag("1");
        p3.setAcCgtIsPlanFlag("0");
        p3.setAcCgtProductSeq(3);
        list.add(p3);

        ProductExtend p4 = new ProductExtend();
        p4.setProductId("P004");
        p4.setAcCgtCartonCode("6901028000105");
        p4.setAcCgtName("红金龙(硬红)");
        p4.setAcCgtPriceSegmentCode("P01");
        p4.setAcCgtPriceSegmentName("11-15元");
        p4.setAcCgtBrandCode("B02");
        p4.setAcCgtBrandName("红金龙");
        p4.setAcCgtTaxAllotPrice(new BigDecimal("48.000000"));
        p4.setAcCgtTradePrice(new BigDecimal("62.000000"));
        p4.setAcCgtMediumBranceFlag("0");
        p4.setAcCgtTinyFlag("0");
        p4.setAcCgtTarVal(new BigDecimal("9.0"));
        p4.setAcCgtOnSaleFlag("1");
        p4.setAcCgtIsPlanFlag("0");
        p4.setAcCgtProductSeq(4);
        list.add(p4);

        ProductExtend p5 = new ProductExtend();
        p5.setProductId("P005");
        p5.setAcCgtCartonCode("6901028000106");
        p5.setAcCgtName("红金龙(软红)");
        p5.setAcCgtPriceSegmentCode("P02");
        p5.setAcCgtPriceSegmentName("16-20元");
        p5.setAcCgtBrandCode("B02");
        p5.setAcCgtBrandName("红金龙");
        p5.setAcCgtTaxAllotPrice(new BigDecimal("68.000000"));
        p5.setAcCgtTradePrice(new BigDecimal("88.000000"));
        p5.setAcCgtMediumBranceFlag("0");
        p5.setAcCgtTinyFlag("1");
        p5.setAcCgtTarVal(new BigDecimal("8.0"));
        p5.setAcCgtOnSaleFlag("1");
        p5.setAcCgtIsPlanFlag("0");
        p5.setAcCgtProductSeq(5);
        list.add(p5);

        return list;
    }
}
