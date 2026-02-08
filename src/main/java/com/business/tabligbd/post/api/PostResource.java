package com.business.tabligbd.post.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.post.domain.dto.request.CreatePostRequest;
import com.business.tabligbd.post.domain.dto.request.UpdatePostRequest;
import com.business.tabligbd.post.domain.dto.response.PostResponse;
import com.business.tabligbd.post.domain.dto.response.PostWithCommentsResponse;
import com.business.tabligbd.post.service.PostService;
import com.business.tabligbd.post.utils.AppUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequiredArgsConstructor
@RequestMapping(AppUtils.BASE_URL + "/posts")
@Tag(name = "Post", description = "পোস্ট ব্যবস্থাপনা APIs")
public class PostResource {

    private final PostService postService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<PostResponse>> create(@Valid @RequestBody CreatePostRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(postService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<PostResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(postService.getById(id)));
    }

    @GetMapping("/{id}/with-comments")
    public ResponseEntity<ApiResponse<PostWithCommentsResponse>> getPostWithComments(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(ApiResponseBuilder.success(postService.getPostWithComments(id, pageable)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<PostResponse>>> getAllPosts(
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String halkaId,
            @RequestParam(required = false) String feedFor,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PostResponse> posts;

        if (userId != null && !userId.isEmpty()) {
            // Get posts by specific user
            posts = postService.getPostsByUser(userId, pageable);
        } else if (halkaId != null && !halkaId.isEmpty()) {
            // Get posts by halka
            posts = postService.getPostsByHalka(halkaId, pageable);
        } else if (feedFor != null && !feedFor.isEmpty()) {
            // Get personalized feed for user (public + their halka posts)
            posts = postService.getFeedPosts(feedFor, pageable);
        } else {
            // Get all public posts
            posts = postService.getAllPublicPosts(pageable);
        }

        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(posts));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<PostResponse>> update(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePostRequest request
    ) {
        return ResponseEntity.ok(ApiResponseBuilder.success(postService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        postService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<PaginatedResponse<PostResponse>>> searchPosts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String userHalkaId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<PostResponse> posts = postService.searchPosts(keyword, userHalkaId, pageable);
        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(posts));
    }
}
