package com.ming.demoboard.global.dto;

import lombok.Getter;

import java.util.List;

@Getter
public class PagedResponse<T> {
    private final List<T> data;
    private final int page;
    private final int size;
    private final boolean hasNext;

    private PagedResponse(List<T> data, int page, int size, boolean hasNext) {
        this.data = data;
        this.page = page;
        this.size = size;
        this.hasNext = hasNext;
    }

    public static <T> PagedResponse<T> success(List<T> data, int page, int size, boolean hasNext) {
        return new PagedResponse<>(data, page, size, hasNext);
    }
}
