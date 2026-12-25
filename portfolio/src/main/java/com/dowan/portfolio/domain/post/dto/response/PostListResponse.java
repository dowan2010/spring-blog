package com.dowan.portfolio.domain.post.dto.response;

import com.dowan.portfolio.domain.post.entity.Post;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
public record PostListResponse (
    Long id,
    String title,
    String summary,
    List<String> tags,
    LocalDateTime createdAt,
    int viewCount
) {
    public static PostListResponse from(Post post, List<String> tags) {
        return PostListResponse.builder()
                .id(post.getId())
                .title(post.getTitle())
                .summary(post.getSummary())
                .tags(tags)
                .createdAt(post.getCreatedAt())
                .viewCount(post.getViewCount())
                .build();
    }
}
