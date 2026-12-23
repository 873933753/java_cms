package io.github.talelin.latticy.laver.mapper;

import io.github.talelin.latticy.laver.dto.SpuDTO;
import io.github.talelin.latticy.laver.model.SpuDO;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import io.github.talelin.latticy.laver.model.SpuDetailDO;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-22
 */
@Repository
public interface SpuMapper extends BaseMapper<SpuDO> {
    SpuDetailDO getDetail(Long id);

    SpuDetailDO getDetailComplex(Long id);

    // 用于组装成 SpuDetailDO
    List<String> getSpuImgList(Long id);

    List<String> getSpuDetailImgList(Long id);

}
