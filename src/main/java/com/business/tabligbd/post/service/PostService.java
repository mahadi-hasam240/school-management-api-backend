package com.business.tabligbd.post.service;

import com.business.tabligbd.common.exceptions.NotFoundException;
import com.business.tabligbd.post.domain.dto.request.CreatePostRequest;
import com.business.tabligbd.post.domain.dto.request.UpdatePostRequest;
import com.business.tabligbd.post.domain.dto.response.PostResponse;
import com.business.tabligbd.post.domain.dto.response.PostWithCommentsResponse;
import com.business.tabligbd.post.domain.dto.response.CommentResponse;
import com.business.tabligbd.post.domain.entity.Post;
import com.business.tabligbd.post.domain.enums.Privacy;
import com.business.tabligbd.post.mapper.PostMapper;
import com.business.tabligbd.post.mapper.CommentMapper;
import com.business.tabligbd.post.repository.PostRepository;
import com.business.tabligbd.post.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;

    @Transactional
    public PostResponse create(CreatePostRequest request) {
        Post post = PostMapper.toEntity(request);
        Post saved = postRepository.save(post);
        return PostMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public PostResponse getById(Long id) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Post not found: " + id));
        return PostMapper.toResponse(post);
    }

    @Transactional(readOnly = true)
    public PostWithCommentsResponse getPostWithComments(Long id, Pageable commentPageable) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Post not found: " + id));
        
        Page<CommentResponse> comments = commentRepository.findByPostIdOrderByCreatedAtAsc(id, commentPageable)
                .map(CommentMapper::toResponse);
        
        return new PostWithCommentsResponse(
                PostMapper.toResponse(post),
                comments.getContent()
        );
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> getAllPublicPosts(Pageable pageable) {
        return postRepository.findByPrivacyOrderByCreatedAtDesc(Privacy.PUBLIC, pageable)
                .map(PostMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> getPostsByUser(String userId, Pageable pageable) {
        return postRepository.findByUserIdOrderByCreatedAtDesc(userId, pageable)
                .map(PostMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> getPostsByHalka(String userHalkaId, Pageable pageable) {
        return postRepository.findByUserHalkaIdAndPrivacyOrderByCreatedAtDesc(userHalkaId, Privacy.HALKA, pageable)
                .map(PostMapper::toResponse);
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> getFeedPosts(String userHalkaId, Pageable pageable) {
        if (userHalkaId == null || userHalkaId.isEmpty()) {
            return getAllPublicPosts(pageable);
        }
        return postRepository.findFeedPosts(userHalkaId, pageable)
                .map(PostMapper::toResponse);
    }

    @Transactional
    public PostResponse update(Long id, UpdatePostRequest request) {
        Post post = postRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Post not found: " + id));
        
        PostMapper.updateEntity(post, request);
        Post updated = postRepository.save(post);
        return PostMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!postRepository.existsById(id)) {
            throw new NotFoundException("Post not found: " + id);
        }
        // Comments will be deleted automatically via CASCADE
        postRepository.deleteById(id);
    }

    @Transactional
    public void incrementCommentCount(Long postId) {
        postRepository.incrementCommentCount(postId);
    }

    @Transactional
    public void decrementCommentCount(Long postId) {
        postRepository.decrementCommentCount(postId);
    }

    @Transactional(readOnly = true)
    public Page<PostResponse> searchPosts(String keyword, String userHalkaId, Pageable pageable) {
        if (keyword == null || keyword.trim().isEmpty()) {
            // If no keyword provided, return feed posts or public posts
            if (userHalkaId != null && !userHalkaId.isEmpty()) {
                return getFeedPosts(userHalkaId, pageable);
            }
            return getAllPublicPosts(pageable);
        }

        // Search with keyword
        if (userHalkaId != null && !userHalkaId.isEmpty()) {
            return postRepository.searchPosts(keyword.trim(), userHalkaId, pageable)
                    .map(PostMapper::toResponse);
        } else {
            return postRepository.searchPublicPosts(keyword.trim(), pageable)
                    .map(PostMapper::toResponse);
        }
    }
}
