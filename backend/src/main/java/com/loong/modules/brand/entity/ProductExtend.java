package com.loong.modules.brand.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 品规属性设置表
 */
@Data
@TableName("mc04_ism_brand_plan_product")
public class ProductExtend implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 主键ID */
    @TableId("product_id")
    private String productId;

    /** 烟草制品交易业务类型代码 0:国产卷烟，1国产雪茄烟 */
    @TableField("ma02_toba_prod_trade_type_code")
    private String ma02TobaProdTradeTypeCode;

    /** 卷烟编码 */
    @TableField("ac_cgt_carton_code")
    private String acCgtCartonCode;

    /** 卷烟名称 */
    @TableField("ac_cgt_name")
    private String acCgtName;

    /** 卷烟价位段代码 */
    @TableField("ac_cgt_price_segment_code")
    private String acCgtPriceSegmentCode;

    /** 卷烟价位段名称 */
    @TableField("ac_cgt_price_segment_name")
    private String acCgtPriceSegmentName;

    /** 卷烟系列代码 */
    @TableField("ac_cgt_brand_code")
    private String acCgtBrandCode;

    /** 卷烟系列名称 */
    @TableField("ac_cgt_brand_name")
    private String acCgtBrandName;

    /** 含税调拨价格 */
    @TableField("ac_cgt_tax_allot_price")
    private BigDecimal acCgtTaxAllotPrice;

    /** 统一批发价 */
    @TableField("ac_cgt_trade_price")
    private BigDecimal acCgtTradePrice;

    /** 是否中支 */
    @TableField("ac_cgt_medium_brance_flag")
    private String acCgtMediumBranceFlag;

    /** 是否细支 */
    @TableField("ac_cgt_tiny_flag")
    private String acCgtTinyFlag;

    /** 焦油量(mg/支) */
    @TableField("ac_cgt_tar_val")
    private BigDecimal acCgtTarVal;

    /** 是否新品 */
    @TableField("ac_cgt_new_product_flag")
    private String acCgtNewProductFlag;

    /** 品规类型编码 1战略 2重点 3支撑 4补充 */
    @TableField("ac_cgt_product_type_code")
    private String acCgtProductTypeCode;

    /** 是否关注品规 */
    @TableField("ac_cgt_focus_product_flag")
    private String acCgtFocusProductFlag;

    /** 是否在销 */
    @TableField("ac_cgt_on_sale_flag")
    private String acCgtOnSaleFlag;

    /** 卷烟顺序 */
    @TableField("ac_cgt_product_seq")
    private Integer acCgtProductSeq;

    /** 是否是规划卷烟 0:否 1:是 */
    @TableField("ac_cgt_is_plan_flag")
    private String acCgtIsPlanFlag;

    /** 创建人ID */
    @TableField("create_id")
    private String createId;

    /** 创建人名称 */
    @TableField("create_name")
    private String createName;

    /** 创建时间 */
    @TableField("create_time")
    private LocalDateTime createTime;

    /** 修改人ID */
    @TableField("update_id")
    private String updateId;

    /** 修改人名称 */
    @TableField("update_name")
    private String updateName;

    /** 修改时间 */
    @TableField("update_time")
    private LocalDateTime updateTime;

    /** 工业公司code */
    @TableField("icom_code")
    private String icomCode;
}
