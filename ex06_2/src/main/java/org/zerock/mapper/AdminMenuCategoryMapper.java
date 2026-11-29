package org.zerock.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import org.zerock.domain.PendingMenuVO;

public interface AdminMenuCategoryMapper {
    List<PendingMenuVO> pending(@Param("monday") java.sql.Date monday);
    int confirm(@Param("menuId") long menuId, @Param("category") String category, @Param("monday") java.sql.Date monday);
}
