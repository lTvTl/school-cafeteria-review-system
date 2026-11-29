package org.zerock.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.PreferredMenuVO;

public interface PreferredMenuMapper {
    List<PreferredMenuVO> list(@Param("category") String category, @Param("ratingBand") Integer ratingBand,
                               @Param("sort") String sort);
}
