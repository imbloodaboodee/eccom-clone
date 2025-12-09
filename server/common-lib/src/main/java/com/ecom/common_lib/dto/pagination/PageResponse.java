package com.ecom.common_lib.dto.pagination;

import lombok.Builder;
import java.util.List;

@Builder
public record PageResponse<T>(
        List<T> data,
        int page,
        int size,
        long totalElements,
        int totalPages) {
}

