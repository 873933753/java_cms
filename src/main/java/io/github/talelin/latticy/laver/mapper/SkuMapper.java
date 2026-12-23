package io.github.talelin.latticy.laver.mapper;

import io.github.talelin.latticy.laver.model.SkuDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-22
 */
public interface SkuMapper extends BaseMapper<SkuDO> {
    List<SkuDO> getBySpuId(Long spuId);
}
