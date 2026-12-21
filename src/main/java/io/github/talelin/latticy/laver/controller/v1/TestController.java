package io.github.talelin.latticy.laver.controller.v1;

import io.github.talelin.latticy.laver.mapper.BannerMapper;
import io.github.talelin.latticy.laver.model.BannerDO;
import io.github.talelin.latticy.laver.service.TestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/v1/test")
public class TestController {
    @Autowired
    private TestService testService;

    // 测试接口
    @GetMapping("/test1")
    public String test1(){
        return "hahaxx111222333444555";
    }

    // 测试查询数据
    @GetMapping("/test2")
    public List<BannerDO> test2(){
        return this.testService.getBanners();
    }

    // 测试插入数据并获取主键id
    @GetMapping("/test3")
    public long test3(){
        return this.testService.insertBanner();
    }

    // 测试用注解写SQl
    @GetMapping("/test4")
    public List<BannerDO> test4(){
        return this.testService.getBanners1();
    }

    @Autowired
    private BannerMapper bannerMapper;

    // 测试继承BaeMapper直接用查询
    @GetMapping("/test5")
    public List<BannerDO> test5(){
        return this.bannerMapper.selectList(null);
    }
}
