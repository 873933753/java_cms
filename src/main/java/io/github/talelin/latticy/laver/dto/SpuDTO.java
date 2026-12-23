package io.github.talelin.latticy.laver.dto;


import io.github.talelin.autoconfigure.validator.Length;
import lombok.Data;

import javax.validation.constraints.*;
import java.util.List;

@Data
public class SpuDTO {
    // spu表的基本信息
    @NotBlank
    @Length(min = 1, max = 128)
    private String title;

    @Length(min = 1, max = 255)
    private String subtitle;

    @Length(min = 1, max = 255)
    private String img;

    @Length(min = 1, max = 255)
    private String forThemeImg;

    @Positive
    @NotNull
    private Long categoryId;

    @Max(1)
    @Min(0)
    private Integer online;

    @Positive
    private Integer sketchSpecId;

    @Positive
    private Integer defaultSkuId;

    @NotBlank
    @Length(min = 1, max = 20)
    private String price;

    @Length(min = 1, max = 20)
    private String discountPrice;

    @Length(min = 1, max = 255)
    private String description;

    @Length(min = 1, max = 255)
    private String tags;

    // spu从表的信息

    // 这里集合类型的验证可以写自定义校验注解
    // 枚举类型如何验证？
    private List<Integer> specKeyIdList;

    private List<String> spuImgList;

    private List<String> spuDetailImgList;
}
