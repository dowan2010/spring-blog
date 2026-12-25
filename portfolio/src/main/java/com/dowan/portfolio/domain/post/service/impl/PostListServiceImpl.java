package com.dowan.portfolio.domain.post.service.impl;

import com.dowan.portfolio.domain.post.dto.response.PostListResponse;
import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;
import com.dowan.portfolio.domain.post.entity.Post;
import com.dowan.portfolio.domain.post.entity.PostTag;
import com.dowan.portfolio.domain.post.repository.PostListRepository;
import com.dowan.portfolio.domain.post.repository.PostTagRepository;
import com.dowan.portfolio.domain.post.service.PostListService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostListServiceImpl implements PostListService {
    private final PostListRepository postListRepository;
    private final PostTagRepository postTagRepository;

    @Transactional(readOnly = true)
    @Override
    public PostPageResponse findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Post> postPage = postListRepository.findByDeletedAtIsNullOrderByCreatedAtDesc(pageable);

        List<Post> posts = postPage.getContent();


        List<PostListResponse> postListResponses = posts.stream()
                .map(post -> {
                    List<PostTag> postTag = postTagRepository.findAllByPost(post);
                    List<String> tagNames = postTag.stream().map(
                            pTag -> pTag.getTag().getName()
                    ).toList();

                    return PostListResponse.from(post, tagNames);
                }).toList();

        return PostPageResponse.from(
                postListResponses,
                postPage.getTotalElements(),
                postPage.getTotalPages(),
                postPage.getNumber()
        );
    }
}
