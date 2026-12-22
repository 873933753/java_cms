package io.github.talelin.latticy.laver.model;

import lombok.Data;

import java.util.List;

// spu 详情页返回的数据，在 SpuDO 基础上还有sku信息和spuimgs信息
@Data
public class SpuDetailDO extends SpuDO{
    // 需要关联 category表 - Spu表只有categoryId没有categoryName
    private String categoryName;

    // 关联spec_key表 可视规格key名
    private String sketchSpecKeyName;

    // 管理 规格表
    private String defaultSkuTitle;

    // 关联 spu_img表 - banner
    private List<String> spuImgList;

    // 对应 spu_detail_img表
    private List<String> spuDetailImgList;
}
