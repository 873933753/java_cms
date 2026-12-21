package io.github.talelin.latticy.laver.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@TableName("banner_item")
public class BannerItemDO {
    // mybatis
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    private String img;
    private String keyword;
    private Integer type;
    private Long bannerId;
    private String name;

}
