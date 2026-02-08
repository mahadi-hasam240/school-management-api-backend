package com.business.tabligbd.common.response;

import java.util.List;

public record PaginatedResponse<T>(
        List<T> content,
        PaginationMeta pagination
) {}
