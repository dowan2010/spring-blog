package com.dowan.portfolio.domain.post.service;

import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;

public interface PostListService {
    PostPageResponse findAll(int page, int size);
}
