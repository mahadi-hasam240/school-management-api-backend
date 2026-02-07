package com.business.tabligbd.post.mapper;

import com.business.tabligbd.post.domain.dto.request.CreatePostRequest;
import com.business.tabligbd.post.domain.dto.request.UpdatePostRequest;
import com.business.tabligbd.post.domain.dto.response.PostResponse;
import com.business.tabligbd.post.domain.entity.Post;
import com.business.tabligbd.post.domain.enums.Privacy;

public final class PostMapper {
    private PostMapper() {}

    public static Post toEntity(CreatePostRequest req) {
        Post post = new Post();
        post.setUserId(req.userId());
        post.setUserName(req.userName());
        post.setUserHalkaId(req.userHalkaId());
        post.setText(req.text());
        
        if (req.privacy() != null && !req.privacy().isEmpty()) {
            post.setPrivacy(Privacy.fromValue(req.privacy()));
        } else {
            post.setPrivacy(Privacy.PUBLIC);
        }
        
        post.setCommentCount(0);
        return post;
    }

    public static void updateEntity(Post post, UpdatePostRequest req) {
        post.setText(req.text());
        
        if (req.privacy() != null && !req.privacy().isEmpty()) {
            post.setPrivacy(Privacy.fromValue(req.privacy()));
        }
    }

    public static PostResponse toResponse(Post post) {
        return new PostResponse(
                post.getId(),
                post.getUserId(),
                post.getUserName(),
                post.getUserHalkaId(),
                post.getText(),
                post.getPrivacy().getValue(),
                post.getCommentCount(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}
