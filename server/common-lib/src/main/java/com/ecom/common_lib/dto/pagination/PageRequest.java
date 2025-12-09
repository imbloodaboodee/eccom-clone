package com.ecom.common_lib.dto.pagination;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PageRequest {
    private int page = 0;
    private int size = 10;

    private String sortBy;
    private String sortDirection;

    private int offset = 0;
}
