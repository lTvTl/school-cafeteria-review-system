package org.zerock.domain;

import java.util.Date;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PreferredMenuVO extends MenuVO {
    private Date lastServed;
    public String getCategoryLabel() { return MenuCategory.fromCode(getCategory()).getLabel(); }
}
