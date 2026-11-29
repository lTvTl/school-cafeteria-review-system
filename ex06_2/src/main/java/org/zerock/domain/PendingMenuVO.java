package org.zerock.domain;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PendingMenuVO extends MenuVO {
    private String firstDay;
    private String servings;
}
