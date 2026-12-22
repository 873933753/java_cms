package io.github.talelin.latticy.laver.controller.v1;


import com.baomidou.mybatisplus.core.metadata.IPage;
import io.github.talelin.latticy.common.mybatis.Page;
import io.github.talelin.latticy.common.util.PageUtil;
import io.github.talelin.latticy.laver.model.SpuDetailDO;
import io.github.talelin.latticy.laver.service.SpuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import io.github.talelin.latticy.laver.model.SpuDO;
import io.github.talelin.latticy.vo.CreatedVO;
import io.github.talelin.latticy.vo.DeletedVO;
import io.github.talelin.latticy.vo.PageResponseVO;
import io.github.talelin.latticy.vo.UpdatedVO;

import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.Positive;

import org.springframework.web.bind.annotation.RestController;

/**
* @author generator@TaleLin
* @since 2026-12-22
*/
@RestController
@RequestMapping("/v1/spu")
@Validated
public class SpuController {

    @Autowired
    private SpuService spuService;

    @PostMapping("")
    public CreatedVO create() {
        return new CreatedVO();
    }

    @PutMapping("/{id}")
    public UpdatedVO update(@PathVariable @Positive(message = "{id.positive}") Long id) {
        return new UpdatedVO();
    }



    /* 删除数据 */
    @DeleteMapping("/{id}")
    public DeletedVO delete(@PathVariable @Positive(message = "{id.positive}") Long id) {
        this.spuService.delete(id);
        return new DeletedVO();
    }

    /* 获取详情- 单表 */
    @GetMapping("/{id}")
    public SpuDO get(@PathVariable(value = "id") @Positive(message = "{id.positive}") Long id) {
        return null;
    }

    /* 获取详情 - 多表 */
    @GetMapping("/{id}/detail")
    public SpuDetailDO getDetail(@PathVariable(value = "id") @Positive(message = "{id.positive}") Long id) {
        return this.spuService.getDetail(id);
    }

    @GetMapping("/{id}/detail_complex")
    public SpuDetailDO getDetailComplex(@PathVariable(value = "id") @Positive(message = "{id.positive}") Long id) {
        return this.spuService.getDetailComplex(id);
    }

    @GetMapping("/{id}/detail_compose")
    public SpuDetailDO getDetailCompose(@PathVariable(value = "id") @Positive(message = "{id.positive}") Long id) {
        return this.spuService.getDetailCompose(id);
    }



    /* 分页查询数据 */
    @GetMapping("/page")
    public PageResponseVO<SpuDO> page(
            @RequestParam(name = "count", required = false, defaultValue = "10")
            @Min(value = 1, message = "{page.count.min}")
            @Max(value = 30, message = "{page.count.max}") Long count,
            @RequestParam(name = "page", required = false, defaultValue = "0")
            @Min(value = 0, message = "{page.number.min}") Long page
    ) {
        Page<SpuDO> pager = new Page<>(page,count);
        IPage<SpuDO> paging = spuService.getBaseMapper().selectPage(pager,null);
        // PageUtil中封装了 new PageResponseVO
        return PageUtil.build(paging);
//        return new PageResponseVO<>(paging.getTotal(),paging.getRecords(),paging.getCurrent(),paging.getSize());
    }

}
