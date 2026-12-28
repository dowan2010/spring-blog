package com.dowan.portfolio.domain.post.repository;

import com.dowan.portfolio.domain.post.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    Page<Post> findByDeletedAtIsNullOrderByCreatedAtDesc(Pageable pageable);

    Optional<Post> findByIdAndDeletedAtIsNull(Long id);

    @Query("SELECT p from posts p where (p.title LIKE %:query% or p.content LIKE %:query%) and p.deletedAt is null order by p.createdAt desc")
    Page<Post> search(String query, Pageable pageable);

    @Modifying// 값을 바꾸는 쿼리일때 사용
    @Query("UPDATE posts SET viewCount = viewCount + 1 WHERE id = :id")
    void increaseViewCount(Long id);
}
