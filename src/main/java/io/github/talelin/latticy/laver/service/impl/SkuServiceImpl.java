package io.github.talelin.latticy.laver.service.impl;

import io.github.talelin.autoconfigure.exception.NotFoundException;
import io.github.talelin.latticy.laver.model.SkuDO;
import io.github.talelin.latticy.laver.mapper.SkuMapper;
import io.github.talelin.latticy.laver.service.SkuService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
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
public class SkuServiceImpl extends ServiceImpl<SkuMapper, SkuDO> implements SkuService {

    @Autowired
    private SkuMapper skuMapper;

    @Override
    public List<SkuDO> getBySpuId(Long spuId) {
        List<SkuDO> skuDOS = this.skuMapper.getBySpuId(spuId);
        if (skuDOS.isEmpty()){
            throw new NotFoundException();
        }
        return skuDOS;
    }
}
