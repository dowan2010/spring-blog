package com.dowan.portfolio.domain.post.controller;

import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;
import com.dowan.portfolio.domain.post.service.PostListService;
import com.dowan.portfolio.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    private final PostListService postListService;

    @GetMapping
    public ApiResponse<PostPageResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PostPageResponse postPageResponse = postListService.findAll(page, size);

        return ApiResponse.ok(postPageResponse);
    }
}
