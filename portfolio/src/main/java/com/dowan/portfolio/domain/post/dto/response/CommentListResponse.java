package com.dowan.portfolio.domain.post.dto.response;

import com.dowan.portfolio.domain.post.entity.Comment;
import lombok.Builder;

import java.time.LocalDateTime;

@Builder
public record CommentListResponse(
        Long id,
        String nickname,
        String content,
        LocalDateTime createdAt
) {
    public static CommentListResponse from(Comment comment) {
        return CommentListResponse.builder()
                .id(comment.getId())
                .nickname(comment.getNickname())
                .content(comment.getContent())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}
