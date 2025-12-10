package com.ecom.common_lib.utils;

import com.ecom.common_lib.dto.pagination.PageRequest;
import com.ecom.common_lib.dto.pagination.PageResponse;

import java.util.List;

public class PaginationUtils {
    private PaginationUtils() {
    }

    public static <T> PageResponse<T> from(List<T> data, long total, PageRequest req) {
        int totalPages = (int) Math.ceil((double) total / req.getSize());

        return PageResponse.<T>builder()
                .data(data)
                .page(req.getPage())
                .size(req.getSize())
                .totalElements(total)
                .totalPages(totalPages)
                .build();
    }
}
