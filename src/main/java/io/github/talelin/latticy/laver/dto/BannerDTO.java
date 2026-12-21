package io.github.talelin.latticy.laver.dto;

import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

@Getter
@Setter
public class BannerDTO {
    // 如果name没有传，Length并不会校验
    @NotBlank
    @Length(min = 2,max = 20)
    private String name;

    @Length(min = 2,max = 30)
    private String title;

    @Length(min = 2,max= 256)
    private String description;

    @Length(min = 2,max = 256)
    private String img;


}
