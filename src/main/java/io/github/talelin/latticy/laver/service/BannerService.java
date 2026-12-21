package io.github.talelin.latticy.laver.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.github.talelin.autoconfigure.exception.NotFoundException;
import io.github.talelin.latticy.laver.bo.BannerWithItemsBO;
import io.github.talelin.latticy.laver.dto.BannerDTO;
import io.github.talelin.latticy.laver.mapper.BannerItemMapper;
import io.github.talelin.latticy.laver.mapper.BannerMapper;
import io.github.talelin.latticy.laver.model.BannerDO;
import io.github.talelin.latticy.laver.model.BannerItemDO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
// 继承ServiceImpl可以不用写一些简单的方法<BannerService要操作的mapper，mapper所要操作的DO模型>
public class BannerService extends ServiceImpl<BannerMapper, BannerDO> {

    @Autowired
    private BannerItemMapper bannerItemMapper;

    public void update(BannerDTO bannerDTO,Long id){
        // 数据库查询出来的
        BannerDO bannerDO = this.getById(id);
        // 没有这个id的数据
        if (bannerDO == null){
            // NotFoundException 接受四种参数形式，无参，message，一种是只传code，另一是传code和message（不推荐硬编码）
            throw new NotFoundException(20000);
        }
        // 有做属性的复制,将bannerDTO前端传入复制到bannerDO模型上
        BeanUtils.copyProperties(bannerDTO,bannerDO);
        // 更新数据 - ServiceImpl中的方法
        this.updateById(bannerDO);
    }


    public void delete(Long id){
        BannerDO bannerDO = this.getById(id);
        if (bannerDO == null){
            throw new NotFoundException(20000);
        }
        this.removeById(id);
//        this.getBaseMapper().deleteById(id);
    }


    @Transactional // 事务，防止主表删了从表数据未删除
    public void deleteWithItems(Long id){
        // 删除banner
        BannerDO bannerDO = this.getById(id);
        if (bannerDO == null){
            throw new NotFoundException(20000);
        }
        this.removeById(id);

        // 删除bannerItems - 有2种方式
        // 1. 循环删除-SQL次数101次
        // 2. deletebatch-2次，先查询并提取主键
        // 2. 条件删除-1次，直接根据条件删除
        LambdaQueryWrapper<BannerItemDO> lambdaQuery = new LambdaQueryWrapper<>();
        lambdaQuery.eq(BannerItemDO::getBannerId, id);
        List<BannerItemDO> bannerItems = this.bannerItemMapper.selectList(lambdaQuery);
        bannerItems.forEach(bannerItemDO -> {
            bannerItemMapper.deleteById(bannerItemDO.getId());
        });

        /*// 提取所有bannerItem的主键id
        List<Long> ids = bannerItems.stream()
                .map(BannerItemDO::getId)
                .collect(Collectors.toList());

        // 批量删除
        if (!ids.isEmpty()) {
            this.bannerItemMapper.deleteBatchIds(ids);
        }*/

        // 2.条件删除 - 删除该banner下的所有bannerItem
        /*LambdaQueryWrapper<BannerItemDO> lambdaQuery =
                new LambdaQueryWrapper<>();
        lambdaQuery.eq(BannerItemDO::getBannerId, id);

        bannerItemMapper.delete(lambdaQuery);*/
    }


    // 查详情，同时需要查bannerItems
    /* 两种方式
    * 1. 单表查：先查banner表，再查banner_items表
    * 2. join联表查
    * */
    public BannerWithItemsBO detail(Long id){
        // 查banner
        BannerDO bannerDO = this.getById(id);
        if (bannerDO == null){
            throw new NotFoundException(20000);
        }
        /* queryWrapper两种方式 */
        // 1. new QueryWrapper
//        QueryWrapper<BannerItemDO> queryWrapper = new QueryWrapper<>();
//        queryWrapper.eq("banner_id",id);


        // 2. 使用 LambdaQueryWrapper(推荐)
        // 查banner下的items
        LambdaQueryWrapper<BannerItemDO> lambdaQuery = new LambdaQueryWrapper<>();
        // eq等于 =,nq不等于，like模糊匹配，between范围，isNull为null
        lambdaQuery.eq(BannerItemDO::getBannerId, id);

        List<BannerItemDO> bannerItems = this.bannerItemMapper.selectList(lambdaQuery);


//        return bannerDO;
        return new BannerWithItemsBO(bannerDO,bannerItems);
    }}
