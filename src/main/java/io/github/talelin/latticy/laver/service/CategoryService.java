package io.github.talelin.latticy.laver.service;

import io.github.talelin.latticy.laver.model.CategoryDO;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author generator@TaleLin
 * @since 2026-12-23
 */
public interface CategoryService extends IService<CategoryDO> {
    // 校验通过categoryId能否查到rootCategoryId
    CategoryDO getCategoryById(Long id);
}
