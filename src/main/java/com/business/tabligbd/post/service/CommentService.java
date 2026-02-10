package com.business.tabligbd.post.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.post.domain.dto.request.CreateCommentRequest;
import com.business.tabligbd.post.domain.dto.response.CommentResponse;
import com.business.tabligbd.post.domain.entity.Comment;
import com.business.tabligbd.post.mapper.CommentMapper;
import com.business.tabligbd.post.repository.CommentRepository;
import com.business.tabligbd.post.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final PostService postService;

    @Transactional
    public CommentResponse create(CreateCommentRequest request) {
        // Verify post exists
        if (!postRepository.existsById(request.postId())) {
            throw new NotFoundException("Post not found: " + request.postId());
        }

        Comment comment = CommentMapper.toEntity(request);
        Comment saved = commentRepository.save(comment);

        // Increment comment count on the post
        postService.incrementCommentCount(request.postId());

        return CommentMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public CommentResponse getById(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Comment not found: " + id));
        return CommentMapper.toResponse(comment);
    }

    @Transactional(readOnly = true)
    public Page<CommentResponse> getCommentsByPost(Long postId, Pageable pageable) {
        // Verify post exists
        if (!postRepository.existsById(postId)) {
            throw new NotFoundException("Post not found: " + postId);
        }

        return commentRepository.findByPostIdOrderByCreatedAtAsc(postId, pageable)
                .map(CommentMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<CommentResponse> getCommentsByUser(String userId, Pageable pageable) {
        return commentRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable)
                .map(CommentMapper::toResponse);
    }

    @Transactional
    public void delete(Long id) {
        Comment comment = commentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Comment not found: " + id));

        Long postId = comment.getPostId();
        commentRepository.deleteById(id);

        // Decrement comment count on the post
        postService.decrementCommentCount(postId);
    }
}
