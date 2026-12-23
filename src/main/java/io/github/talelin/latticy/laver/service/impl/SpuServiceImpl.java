package io.github.talelin.latticy.laver.service.impl;

import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import io.github.talelin.autoconfigure.exception.NotFoundException;
import io.github.talelin.latticy.laver.dto.SpuDTO;
import io.github.talelin.latticy.laver.model.*;
import io.github.talelin.latticy.laver.mapper.SpuMapper;
import io.github.talelin.latticy.laver.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-22
 */
@Service
public class SpuServiceImpl extends ServiceImpl<SpuMapper, SpuDO> implements SpuService {

    @Autowired
    private SpuMapper spuMapper;

    /* 详情 */
    // 3次join
    @Override
    public SpuDetailDO getDetail(Long id) {
        // this 指向的是当前的 SpuServiceImpl 对象，而不是 SpuMapper 对象
        SpuDetailDO spuDetailDO = this.spuMapper.getDetail(id);
        if (spuDetailDO == null){
            throw new NotFoundException();
        }
        return spuDetailDO;
    }


    // 联表5次join
    @Override
    public SpuDetailDO getDetailComplex(Long id) {
        SpuDetailDO spuDetailDO = this.spuMapper.getDetailComplex(id);
        if (spuDetailDO == null){
            throw new NotFoundException();
        }
        return spuDetailDO;
    }

    // 3次join+2次单表查询 - 自己优化的
    @Override
    public SpuDetailDO getDetailCompose(Long id) {
        // 1. 3次join的查询
        SpuDetailDO spuDetailDO = this.spuMapper.getDetail(id);

        // 2. 查spuImgList
        List<String> spuImgList = this.spuMapper.getSpuImgList(id);
        spuDetailDO.setSpuImgList(spuImgList);

        // 3. 查spuDetailImgList
        List<String> spuDetailImgList = this.spuMapper.getSpuDetailImgList(id);
        spuDetailDO.setSpuDetailImgList(spuDetailImgList);

        return spuDetailDO;
    }


    /* 删除 */
    @Override
    public boolean delete(Long id) {
        SpuDO spuDO = this.getById(id);
        if (spuDO == null){
            throw new NotFoundException();
        }
        boolean result = this.removeById(id);
        return result;
    }


    @Autowired
    private CategoryService categoryService;

    /* 创建 */
    @Override
    @Transactional
    public void create(SpuDTO spuDTO) {
        /* 存spu表的基础数据 */
        // DTO是前端传过来的，DO是插入数据库的模型
        SpuDO spuDO = new SpuDO();
        BeanUtils.copyProperties(spuDTO,spuDO);

        // 校验能否查到分类，且获取分类的parentId存入 DO的rootCategoryId
        CategoryDO categoryDO = this.categoryService.getCategoryById(spuDO.getCategoryId());
        spuDO.setRootCategoryId(categoryDO.getParentId());
        this.save(spuDO);

        Integer spuId = spuDO.getId().intValue();

        /*spu_img表*/
        // 存spuImgList到spu_img表
        List<String> spuImgList = spuDTO.getSpuImgList();
        // CollectionUtils.isEmpty可以同时判断list == null || list.isEmpty()
        if (!CollectionUtils.isEmpty(spuImgList)) {
            this.insertSpuImgList(spuImgList, spuId);
        }

        /*spu_detail_img表*/
        List<String> spuDetailImgList = spuDTO.getSpuDetailImgList();
        if(!CollectionUtils.isEmpty(spuDetailImgList)){
            this.insertSpuDetailImgList(spuDetailImgList,spuId);
        }

        /* 操作中间表 */
        List<Integer> specKeyIdList = spuDTO.getSpecKeyIdList();
        if(!CollectionUtils.isEmpty(specKeyIdList)){
            this.insetSpuKeyIdList(specKeyIdList,spuId);
        }
    }


    @Autowired
    private SpuImgService spuImgService;

    @Autowired
    private SpuDetailImgService spuDetailImgService;

    @Autowired
    private SpuKeyService spuKeyService;

    // 批量插入spuImg
    private void insertSpuImgList(List<String> spuImgList,Integer spuId){
        List<SpuImgDO> spuImgDOList = spuImgList.stream().map(img -> {
            SpuImgDO spuImgDO = new SpuImgDO();
            spuImgDO.setImg(img);
            spuImgDO.setSpuId(spuId);
            return  spuImgDO;
        }).collect(Collectors.toList());
        this.spuImgService.saveBatch(spuImgDOList);
    }

    // 批量插入detailImg - spuDetailImgList
    private void insertSpuDetailImgList(List<String> spuDetailImgList,Integer spuId){
        List<SpuDetailImgDO> spuDetailImgDOList = new ArrayList<>(spuDetailImgList.size());
//        for(int i=0;i<spuDetailImgDOList.size();i++)
        for (String img : spuDetailImgList) {
            // spu_detail_img 表中的 index 字段不能为空，且没有默认值
            // 因为 SpuDetailImgDO 上有链式调用
            spuDetailImgDOList.add(new SpuDetailImgDO()
                    .setImg(img).setSpuId(spuId).setIndex(spuDetailImgDOList.size()));
        }
        this.spuDetailImgService.saveBatch(spuDetailImgDOList);
    }

    // 插入specKeyIdList
    private void insetSpuKeyIdList(List<Integer> specKeyIdList,Integer spuId){
        List<SpuKeyDO> spuKeyDOList = specKeyIdList.stream().map(keyId -> {
            SpuKeyDO spuKeyDO = new SpuKeyDO();
            spuKeyDO.setSpuId(spuId)
                    .setSpecKeyId(keyId);

            return spuKeyDO;
        }).collect(Collectors.toList());
        this.spuKeyService.saveBatch(spuKeyDOList);

    }


}
