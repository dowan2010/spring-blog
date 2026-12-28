package com.dowan.portfolio.domain.post.service.impl;

import com.dowan.portfolio.domain.post.dto.response.CommentListResponse;
import com.dowan.portfolio.domain.post.dto.response.PostDetailResponse;
import com.dowan.portfolio.domain.post.dto.response.PostListResponse;
import com.dowan.portfolio.domain.post.dto.response.PostPageResponse;
import com.dowan.portfolio.domain.post.entity.Comment;
import com.dowan.portfolio.domain.post.entity.Post;
import com.dowan.portfolio.domain.post.entity.PostTag;
import com.dowan.portfolio.domain.post.error.exception.InvalidSearchKeywordException;
import com.dowan.portfolio.domain.post.error.exception.PostNotFoundException;
import com.dowan.portfolio.domain.post.repository.CommentRepository;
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
    private final CommentRepository commentRepository;

    @Transactional(readOnly = true)
    @Override
    public PostPageResponse findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);

        Page<Post> postPage = postRepository.findByDeletedAtIsNullOrderByCreatedAtDesc(pageable);

        PostPageResponse response = getPageResponse(postPage);

        return response;
    }

    @Transactional
    @Override
    public PostDetailResponse findById(Long id) {
        postRepository.increaseViewCount(id);

        Post post = postRepository.findByIdAndDeletedAtIsNull(id).orElseThrow(PostNotFoundException::new);

        List<String> tagNames = getTagNames(post);

        PostDetailResponse postDetailResponse = PostDetailResponse.from(post, tagNames);

        return postDetailResponse;
    }

    @Transactional(readOnly = true)
    @Override
    public PostPageResponse search(String query, int page, int size) {
        if (query.isBlank()) {
            throw new InvalidSearchKeywordException();
        }

        Pageable pageable = PageRequest.of(page, size);

        Page<Post> postPage = postRepository.search(query, pageable);

        PostPageResponse postPageResponse = getPageResponse(postPage);

        return postPageResponse;
    }

    @Transactional(readOnly = true)
    @Override
    public List<CommentListResponse> findCommentsByPostId(Long postId) {
        if (postRepository.findByIdAndDeletedAtIsNull(postId).isEmpty()) {
            throw new PostNotFoundException();
        }

        List<Comment> comments = commentRepository.findByPostIdOrderByCreatedAtAsc(postId);

        List<CommentListResponse> commentListResponses = comments.stream()
                .map(comment -> CommentListResponse.from(comment))
                .toList();

        return commentListResponses;
    }

    private List<String> getTagNames(Post post) {
        List<PostTag> postTags = postTagRepository.findAllByPost(post);
        List<String> tagNames = postTags.stream().map(
                pTag -> pTag.getTag().getName()
        ).toList();
        return tagNames;
    }

    private PostPageResponse getPageResponse(Page<Post> postPage) {
        List<Post> posts = postPage.getContent();

        List<PostListResponse> postListResponses = posts.stream()
                .map(post -> {
                    List<String> tagNames = getTagNames(post);

                    return PostListResponse.from(post, tagNames);
                }).toList();

        PostPageResponse response = PostPageResponse.from(
                postListResponses,
                postPage.getTotalElements(),
                postPage.getTotalPages(),
                postPage.getNumber());
        return response;
    }
}
