package com.business.tabligbd.post.repository;

import com.business.tabligbd.post.domain.entity.Post;
import com.business.tabligbd.post.domain.enums.Privacy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface PostRepository extends JpaRepository<Post, Long> {

    // Get all public posts
    Page<Post> findByPrivacyOrderByCreatedAtDesc(Privacy privacy, Pageable pageable);

    // Get posts by user
    Page<Post> findByUserIdOrderByCreatedAtDesc(String userId, Pageable pageable);

    // Get posts by halka (for halka privacy)
    Page<Post> findByUserHalkaIdAndPrivacyOrderByCreatedAtDesc(String userHalkaId, Privacy privacy, Pageable pageable);

    // Get posts for feed (public + user's halka posts)
    @Query("SELECT p FROM Post p WHERE p.privacy = 'PUBLIC' OR " +
           "(p.privacy = 'HALKA' AND p.userHalkaId = :userHalkaId) " +
           "ORDER BY p.createdAt DESC")
    Page<Post> findFeedPosts(@Param("userHalkaId") String userHalkaId, Pageable pageable);

    // Increment comment count
    @Modifying
    @Query("UPDATE Post p SET p.commentCount = p.commentCount + 1 WHERE p.id = :postId")
    void incrementCommentCount(@Param("postId") Long postId);

    // Decrement comment count
    @Modifying
    @Query("UPDATE Post p SET p.commentCount = p.commentCount - 1 WHERE p.id = :postId AND p.commentCount > 0")
    void decrementCommentCount(@Param("postId") Long postId);

    // Search posts by keyword in text or username
    @Query("SELECT p FROM Post p WHERE " +
           "(LOWER(p.text) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.userName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND (p.privacy = 'PUBLIC' OR " +
           "(p.privacy = 'HALKA' AND p.userHalkaId = :userHalkaId)) " +
           "ORDER BY p.createdAt DESC")
    Page<Post> searchPosts(@Param("keyword") String keyword, 
                          @Param("userHalkaId") String userHalkaId, 
                          Pageable pageable);

    // Search public posts only
    @Query("SELECT p FROM Post p WHERE " +
           "(LOWER(p.text) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(p.userName) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
           "AND p.privacy = 'PUBLIC' " +
           "ORDER BY p.createdAt DESC")
    Page<Post> searchPublicPosts(@Param("keyword") String keyword, Pageable pageable);
}
