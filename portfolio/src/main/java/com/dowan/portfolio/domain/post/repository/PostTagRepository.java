package com.dowan.portfolio.domain.post.repository;

import com.dowan.portfolio.domain.post.entity.Post;
import com.dowan.portfolio.domain.post.entity.PostTag;
import com.dowan.portfolio.domain.post.entity.PostTagId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostTagRepository extends JpaRepository<PostTag, PostTagId> {
    List<PostTag> findAllByPost(Post post);
}
