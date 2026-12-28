package com.dowan.portfolio.domain.post.service;

import com.dowan.portfolio.domain.post.dto.response.CommentListResponse;
import com.dowan.portfolio.domain.post.dto.response.PostDetailResponse;
import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;

import java.util.List;

public interface PostService {
    PostPageResponse findAll(int page, int size);

    PostDetailResponse findById(Long id);

    PostPageResponse search(String query, int page, int size);

    List<CommentListResponse> findCommentsByPostId(Long postId);
}
