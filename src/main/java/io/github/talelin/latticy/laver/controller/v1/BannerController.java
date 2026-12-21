package io.github.talelin.latticy.laver.controller.v1;

import com.baomidou.mybatisplus.core.metadata.IPage;
import io.github.talelin.latticy.common.mybatis.Page;
import io.github.talelin.latticy.laver.bo.BannerWithItemsBO;
import io.github.talelin.latticy.laver.dto.BannerDTO;
import io.github.talelin.latticy.laver.model.BannerDO;
import io.github.talelin.latticy.laver.service.BannerService;
import io.github.talelin.latticy.vo.DeletedVO;
import io.github.talelin.latticy.vo.PageResponseVO;
import io.github.talelin.latticy.vo.UpdatedVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.Positive;

@RestController
@RequestMapping("/v1/banner")
@Validated
public class BannerController {

    // page 和 count 参数非必传
    @GetMapping("/pageTest")
    public void getBannersTest(@RequestParam(name = "page",required = false,defaultValue = "0")
                           @Min(value = 0) Integer page,
                           @RequestParam(name = "count",required = false,defaultValue = "10")
                           @Min(value = 1) @Max(value = 30) Integer count){

    }

    @Autowired
    private BannerService bannerService;

    /* banner的业务逻辑 */

    // 分页查询
    @GetMapping("/page")
    public PageResponseVO<BannerDO> getBanners(@RequestParam(name = "page",required = false,defaultValue = "0")
                           @Min(value = 0) Integer page,
                                     @RequestParam(name = "count",required = false,defaultValue = "10")
                           @Min(value = 1) @Max(value = 30) Integer count){
        // mybatis plus的分页对象的page是从1开始的，这里使用lin的从0开始
        Page<BannerDO> pager = new Page<>(page,count);
        // selectPage(page对象，queryWrapper查询构造器-查询条件，目前查所有所以是null)
        IPage<BannerDO> paging= bannerService.getBaseMapper().selectPage(pager,null);
        return new PageResponseVO<>(paging.getTotal(),paging.getRecords(),paging.getCurrent(),paging.getSize());

    }


    /* 更新数据 */
    // 1- 接收前端参数 BannerDTO,@Validated 启动 dto的验证
    // 2- 校验id为正数
    // 3- 更新数据
    // 4- 返回更新成功的消息VO，updateVO默认code码是2
    @PutMapping("/{id}")
    public UpdatedVO updateBannerById(@RequestBody @Validated BannerDTO bannerDTO,
                                      @PathVariable @Positive Long id){
        BannerDTO bannerDTO1 = bannerDTO;
        bannerService.update(bannerDTO,id);
        // 这里是使用UpdateVO，如果是Delete则是DeleteVO
        return new UpdatedVO();
    }

    /* 删除数据 - 只删除banner不删除其在的bannerItems*/
    // DeletedVO
    // 软删除 - 在BannerDO上打上了注解 @TableLogic
    @DeleteMapping("/{id}")
    public DeletedVO deleteBannerById(@PathVariable @Positive Long id){
        bannerService.delete(id);
        // 这里是使用UpdateVO，如果是Delete则是DeleteVO
        return new DeletedVO();
    }

    /* 删除数据 - 删除banner的同时删除其下的items */
    @DeleteMapping("/{id}/withItems")
    public DeletedVO deleteBannerByIdWithItems(@PathVariable @Positive Long id){
        bannerService.deleteWithItems(id);
        // 这里是使用UpdateVO，如果是Delete则是DeleteVO
        return new DeletedVO();
    }

    /* 查看详情 */
    // 1. 查询 - 需要查两张表（单表orjoin，这里使用单表查询）
    // 2. 组装数据 - BO中组装
    @GetMapping("/{id}")
    public BannerWithItemsBO getDetail(@PathVariable @Positive Long id){
        BannerWithItemsBO bo = bannerService.detail(id);
        return bo;
    }

}
