package com.dowan.portfolio.domain.post.controller;

import com.dowan.portfolio.domain.post.dto.response.CommentListResponse;
import com.dowan.portfolio.domain.post.dto.response.PostDetailResponse;
import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;
import com.dowan.portfolio.domain.post.service.PostService;
import com.dowan.portfolio.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    @GetMapping
    public ApiResponse<PostPageResponse> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PostPageResponse postPageResponse = postService.findAll(page, size);

        return ApiResponse.ok(postPageResponse);
    }

    @GetMapping("/{id}")
    public ApiResponse<PostDetailResponse> findById(
            @PathVariable Long id
    ) {
        PostDetailResponse postDetailResponse = postService.findById(id);

        return ApiResponse.ok(postDetailResponse);
    }

    @GetMapping("/search")
    public ApiResponse<PostPageResponse> search(
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        PostPageResponse postPageResponse = postService.search(query, page, size);

        return ApiResponse.ok(postPageResponse);
    }

    @GetMapping("/{postId}/comments")
    public ApiResponse<List<CommentListResponse>> findAllComments(
            @PathVariable Long postId
    ) {
        List<CommentListResponse> commentListResponse = postService.findCommentsByPostId(postId);

        return ApiResponse.ok(commentListResponse);
    }
}
