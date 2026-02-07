package com.business.tabligbd.post.domain.dto.response;

import java.util.List;

public record PostWithCommentsResponse(
        PostResponse post,
        List<CommentResponse> comments
) {}
