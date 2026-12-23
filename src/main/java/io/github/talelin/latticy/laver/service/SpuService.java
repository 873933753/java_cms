package io.github.talelin.latticy.laver.service;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import io.github.talelin.latticy.laver.dto.SpuDTO;
import io.github.talelin.latticy.laver.mapper.SpuMapper;
import io.github.talelin.latticy.laver.model.SpuDO;
import com.baomidou.mybatisplus.extension.service.IService;
import io.github.talelin.latticy.laver.model.SpuDetailDO;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-22
 */

public interface SpuService extends IService<SpuDO> {

    // 详情
//    SpuDO detail(Long id);

    SpuDetailDO getDetail(Long id);

    SpuDetailDO getDetailComplex(Long id);

    SpuDetailDO getDetailCompose(Long id);

    // 删除
    boolean delete(Long id);

    // 更新数据
//    boolean update();

    // 创建 spu
    void create(SpuDTO spuDTO);

}
