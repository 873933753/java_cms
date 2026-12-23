package io.github.talelin.latticy.laver.service.impl;

import io.github.talelin.latticy.laver.mapper.SpecKeyMapper;
import io.github.talelin.latticy.laver.model.SpecKeyDO;
import io.github.talelin.latticy.laver.service.SpecKeyService;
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
public class SpecKeyServiceImpl extends ServiceImpl<SpecKeyMapper, SpecKeyDO> implements SpecKeyService {

    @Autowired
    private SpecKeyMapper specKeyMapper;

    @Override
    public List<SpecKeyDO> getBySpuId(Long id) {
//        return Collections.emptyList();
        return this.specKeyMapper.getBySpuId(id);
    }
}
