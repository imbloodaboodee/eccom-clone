package com.ecom.common_lib.dto.pagination;

import lombok.Data;

@Data
public class SortRequest {
    private String sortBy;
    private String direction; // ASC / DESC
}
