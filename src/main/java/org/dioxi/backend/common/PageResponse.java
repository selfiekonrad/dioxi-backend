package org.dioxi.backend.common;

import org.springframework.data.domain.Page;

import java.util.List;

// Custom page format instead of Spring's Page, so the API is not tied to the framework.
public record PageResponse<T>(List<T> items, int page, int size, long totalElements, int totalPages) {

    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(page.getContent(), page.getNumber(), page.getSize(),
                page.getTotalElements(), page.getTotalPages());
    }
}
