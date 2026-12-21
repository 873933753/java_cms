package io.github.talelin.latticy.laver.service;

import io.github.talelin.latticy.laver.mapper.BannerMapper;
import io.github.talelin.latticy.laver.model.BannerDO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TestService {
    @Autowired
    private BannerMapper bannerMapper;

    public List<BannerDO> getBanners(){
        return this.bannerMapper.getAllBanners();
    }

    public List<BannerDO> getBanners1(){
        return this.bannerMapper.getAllBanners1();
    }

    public long insertBanner(){
        BannerDO bannerDO = new BannerDO();
        bannerDO.setName("haha");
        bannerDO.setTitle("哈哈的title");

        bannerMapper.insertBanner(bannerDO);
        return bannerDO.getId();
    }
}
