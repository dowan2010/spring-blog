package com.dowan.portfolio.domain.post.service.impl;

import com.dowan.portfolio.domain.post.dto.response.PostDetailResponse;
import com.dowan.portfolio.domain.post.dto.response.PostListResponse;
import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;
import com.dowan.portfolio.domain.post.entity.Post;
import com.dowan.portfolio.domain.post.entity.PostTag;
import com.dowan.portfolio.domain.post.error.exception.PostNotFoundException;
import com.dowan.portfolio.domain.post.repository.PostRepository;
import com.dowan.portfolio.domain.post.repository.PostTagRepository;
import com.dowan.portfolio.domain.post.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final PostTagRepository postTagRepository;

    @Transactional(readOnly = true)
    @Override
    public PostPageResponse findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Post> postPage = postRepository.findByDeletedAtIsNullOrderByCreatedAtDesc(pageable);

        List<Post> posts = postPage.getContent();


        List<PostListResponse> postListResponses = posts.stream()
                .map(post -> {
                    List<PostTag> postTag = postTagRepository.findAllByPost(post);
                    List<String> tagNames = postTag.stream().map(
                            pTag -> pTag.getTag().getName()
                    ).toList();

                    return PostListResponse.from(post, tagNames);
                }).toList();

        PostPageResponse response = PostPageResponse.from(
                postListResponses,
                postPage.getTotalElements(),
                postPage.getTotalPages(),
                postPage.getNumber());

        return response;
    }

    @Transactional
    @Override
    public PostDetailResponse findById(Long id) {
        postRepository.increaseViewCount(id);
        
        Post post = postRepository.findByIdAndDeletedAtIsNull(id).orElseThrow(PostNotFoundException::new);

        List<PostTag> postTags = postTagRepository.findAllByPost(post);

        List<String> tagNames = postTags.stream()
                .map(
                pTag -> pTag.getTag().getName()
        ).toList();

        PostDetailResponse postDetailResponse = PostDetailResponse.from(post, tagNames);

        return postDetailResponse;
    }
}
