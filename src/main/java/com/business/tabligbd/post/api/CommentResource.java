package com.business.tabligbd.post.api;

import com.business.tabligbd.common.builder.ApiResponseBuilder;
import com.business.tabligbd.common.response.ApiResponse;
import com.business.tabligbd.common.response.PaginatedResponse;
import com.business.tabligbd.post.domain.dto.request.CreateCommentRequest;
import com.business.tabligbd.post.domain.dto.response.CommentResponse;
import com.business.tabligbd.post.service.CommentService;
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
@RequestMapping(AppUtils.BASE_URL + "/comments")
@Tag(name = "Comment", description = "মন্তব্য ব্যবস্থাপনা APIs")
public class CommentResource {

    private final CommentService commentService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<ApiResponse<CommentResponse>> create(@Valid @RequestBody CreateCommentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponseBuilder.success(commentService.create(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentResponse>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponseBuilder.success(commentService.getById(id)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<PaginatedResponse<CommentResponse>>> getComments(
            @RequestParam(required = false) Long postId,
            @RequestParam(required = false) String userId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<CommentResponse> comments;

        if (postId != null) {
            // Get comments for a specific post
            comments = commentService.getCommentsByPost(postId, pageable);
        } else if (userId != null && !userId.isEmpty()) {
            // Get comments by a specific user
            comments = commentService.getCommentsByUser(userId, pageable);
        } else {
            throw new IllegalArgumentException("Either postId or userId must be provided");
        }

        return ResponseEntity.ok(ApiResponseBuilder.successPaginated(comments));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        commentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
