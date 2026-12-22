package io.github.talelin.latticy.laver.model;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@TableName("banner") // 指定数据库表名
public class BannerDO {
    @TableId(value = "id",type = IdType.AUTO)
    private Long id;
    private String name;
    private String title;
    private String description;
    private String img;
    @JsonIgnore
    private Date createTime;

    @JsonIgnore
    private Date updateTime;

    @JsonIgnore
    @TableLogic // mybatis plus - 用于软删除
    private Date deleteTime;
}