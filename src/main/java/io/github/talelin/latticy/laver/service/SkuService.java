package io.github.talelin.latticy.laver.service;

import io.github.talelin.latticy.laver.model.SkuDO;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-22
 */
public interface SkuService extends IService<SkuDO> {
    List<SkuDO> getBySpuId(Long spuId);
}
