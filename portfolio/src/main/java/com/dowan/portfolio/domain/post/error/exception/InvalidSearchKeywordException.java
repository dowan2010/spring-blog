package com.dowan.portfolio.domain.post.error.exception;

import com.dowan.portfolio.domain.post.error.PostErrorCode;
import com.dowan.portfolio.global.exception.CustomException;

public class InvalidSearchKeywordException extends CustomException {

    public InvalidSearchKeywordException() {
        super(PostErrorCode.INVALID_REQUEST);
    }
}
