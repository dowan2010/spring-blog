package com.dowan.portfolio.domain.project.controller;

import com.dowan.portfolio.domain.project.dto.response.ProjectDetailResponse;
import com.dowan.portfolio.domain.project.dto.response.ProjectListResponse;
import com.dowan.portfolio.domain.project.service.ProjectService;
import com.dowan.portfolio.global.common.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects")
public class ProjectController {
    private final ProjectService projectService;

    @GetMapping
    public ApiResponse<List<ProjectListResponse>> findAll() {
        List<ProjectListResponse> projectListResponse = projectService.findAll();
        return ApiResponse.ok(projectListResponse);
    }

    @GetMapping("/{id}")
    public ApiResponse<ProjectDetailResponse> findById(@PathVariable Long id) {
        ProjectDetailResponse projectDetailResponse = projectService.findById(id);

        return ApiResponse.ok(projectDetailResponse);
    }
}
