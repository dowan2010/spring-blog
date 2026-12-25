package com.dowan.portfolio.domain.post.error.exception;

import com.dowan.portfolio.domain.post.error.PostErrorCode;
import com.dowan.portfolio.global.exception.CustomException;

public class PostNotFoundException extends CustomException {

    public PostNotFoundException() {
        super(PostErrorCode.POST_NOT_FOUND);
    }
}
