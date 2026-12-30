package com.dowan.portfolio.domain.project.service.impl;

import com.dowan.portfolio.domain.project.dto.response.ProjectDetailResponse;
import com.dowan.portfolio.domain.project.dto.response.ProjectListResponse;
import com.dowan.portfolio.domain.project.entity.Project;
import com.dowan.portfolio.domain.project.entity.ProjectSkill;
import com.dowan.portfolio.domain.project.error.exception.ProjectNotFoundException;
import com.dowan.portfolio.domain.project.repository.ProjectRepository;
import com.dowan.portfolio.domain.project.repository.ProjectSkillRepository;
import com.dowan.portfolio.domain.project.service.ProjectService;
import com.dowan.portfolio.domain.skill.dto.response.SkillListResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final ProjectSkillRepository projectSkillRepository;

    @Override
    public List<ProjectListResponse> findAll() {
        List<Project> projects = projectRepository.findAllByOrderByDisplayOrderAsc();

        List<ProjectListResponse> projectListResponses = projects.stream()
                .map(
                        project -> {
                            List<SkillListResponse> skills = getSkills(project);

                            ProjectListResponse projectListResponse = ProjectListResponse.from(project, skills);

                            return projectListResponse;
                        }
                ).toList();

        return projectListResponses;
    }

    @Override
    public ProjectDetailResponse findById(Long id) {
        Project project = projectRepository.findById(id).orElseThrow(ProjectNotFoundException::new);

        List<SkillListResponse> skills = getSkills(project);

        ProjectDetailResponse projectDetailResponses = ProjectDetailResponse.from(project, skills);

        return projectDetailResponses;
    }

    private List<SkillListResponse> getSkills(Project project) {
        List<ProjectSkill> projectSkills = projectSkillRepository.findAllByProject(project);

        List<SkillListResponse> skills = projectSkills.stream()
                .map(skill -> SkillListResponse.from(skill.getSkill()))
                .toList();
        return skills;
    }
}
