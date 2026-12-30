package com.dowan.portfolio.domain.project.service;

import com.dowan.portfolio.domain.project.dto.response.ProjectDetailResponse;
import com.dowan.portfolio.domain.project.dto.response.ProjectListResponse;

import java.util.List;

public interface ProjectService {
    List<ProjectListResponse> findAll();

    ProjectDetailResponse findById(Long id);
}
