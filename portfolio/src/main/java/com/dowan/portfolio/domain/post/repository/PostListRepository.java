package com.dowan.portfolio.domain.post.repository;

import com.dowan.portfolio.domain.post.entity.Post;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostListRepository extends JpaRepository<Post, Long> {
    Page<Post> findByDeletedAtIsNullOrderByCreatedAtDesc(Pageable pageable);
}
