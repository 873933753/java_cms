package io.github.talelin.latticy.laver.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.github.talelin.latticy.laver.model.SkuDO;
import io.github.talelin.latticy.laver.model.SpecKeyDO;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-22
 */
public interface SpecKeyMapper extends BaseMapper<SpecKeyDO> {
    List<SpecKeyDO> getBySpuId(Long id);
}
