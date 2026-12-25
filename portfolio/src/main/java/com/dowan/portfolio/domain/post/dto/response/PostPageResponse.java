package com.dowan.portfolio.domain.post.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record PostPageResponse (
        List<PostListResponse> content,
        Long totalElements,
        int totalPages,
        int number
) {

    public static PostPageResponse from(
            List<PostListResponse> content,
            Long totalElements,
            int totalPages,
            int number
    ) {
        return PostPageResponse.builder()
                .content(content)
                .totalElements(totalElements)
                .totalPages(totalPages)
                .number(number)
                .build();
    }
}
