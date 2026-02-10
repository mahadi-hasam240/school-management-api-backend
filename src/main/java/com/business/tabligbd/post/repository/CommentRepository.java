package com.business.tabligbd.post.repository;

import com.business.tabligbd.post.domain.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CommentRepository extends JpaRepository<Comment, Long> {

    // Get comments for a post
    Page<Comment> findByPostIdOrderByCreatedAtAsc(Long postId, Pageable pageable);

    // Get comments by user
    Page<Comment> findByUserIdOrderByCreatedAtDesc(String userId, Pageable pageable);

    // Count comments for a post
    long countByPostId(Long postId);

    // Delete all comments for a post (cascade handled by DB, but useful for soft delete)
    @Modifying
    @Query("DELETE FROM Comment c WHERE c.postId = :postId")
    void deleteByPostId(@Param("postId") Long postId);
}
