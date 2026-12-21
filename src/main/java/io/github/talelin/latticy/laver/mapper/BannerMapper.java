package io.github.talelin.latticy.laver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.github.talelin.latticy.laver.model.BannerDO;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BannerMapper extends BaseMapper<BannerDO> {
    List<BannerDO> getAllBanners();

    // 插入数据
    // 返回主键id值
    long insertBanner(BannerDO bannerDO);

    // 用注解的方式写SQL
    // @Select
    // @Insert()
    // @Delete()
    // @Update()
    @Select("SELECT * from banner")
    List<BannerDO> getAllBanners1();

}
