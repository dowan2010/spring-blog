package com.dowan.portfolio.domain.project.error.exception;

import com.dowan.portfolio.domain.project.error.ProjectErrorCode;
import com.dowan.portfolio.global.exception.CustomException;

public class ProjectNotFoundException extends CustomException {

    public ProjectNotFoundException() {
        super(ProjectErrorCode.PROJECT_NOT_FOUND);
    }
}
