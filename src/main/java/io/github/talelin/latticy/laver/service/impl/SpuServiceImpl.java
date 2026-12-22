package io.github.talelin.latticy.laver.service.impl;

import io.github.talelin.autoconfigure.exception.NotFoundException;
import io.github.talelin.latticy.laver.model.SpuDO;
import io.github.talelin.latticy.laver.mapper.SpuMapper;
import io.github.talelin.latticy.laver.model.SpuDetailDO;
import io.github.talelin.latticy.laver.service.SpuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    // 3次join+2次单表查询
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

    // 更新
}
