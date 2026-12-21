package io.github.talelin.latticy.laver.bo;

import io.github.talelin.latticy.laver.model.BannerDO;
import io.github.talelin.latticy.laver.model.BannerItemDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.BeanUtils;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BannerWithItemsBO {
    private Long id;
    private String name;
    private String title;
    private String description;
    private String img;

    private List<BannerItemDO> bannerItems;

    public BannerWithItemsBO(BannerDO bannerDO, List<BannerItemDO> bannerItems){
        BeanUtils.copyProperties(bannerDO,this);
        this.bannerItems = bannerItems;

    }
}
