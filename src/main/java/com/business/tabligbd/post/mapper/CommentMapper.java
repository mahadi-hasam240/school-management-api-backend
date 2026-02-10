package com.business.tabligbd.post.mapper;

import com.business.tabligbd.post.domain.dto.request.CreateCommentRequest;
import com.business.tabligbd.post.domain.dto.response.CommentResponse;
import com.business.tabligbd.post.domain.entity.Comment;

public final class CommentMapper {
    private CommentMapper() {}

    public static Comment toEntity(CreateCommentRequest req) {
        Comment comment = new Comment();
        comment.setPostId(req.postId());
        comment.setUserId(req.userId());
        comment.setUserName(req.userName());
        comment.setText(req.text());
        return comment;
    }

    public static CommentResponse toResponse(Comment comment) {
        return new CommentResponse(
                comment.getId(),
                comment.getPostId(),
                comment.getUserId(),
                comment.getUserName(),
                comment.getText(),
                comment.getCreatedAt()
        );
    }
}
