package com.fmi.agile.planner.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.dto.project.ProjectRequest;
import com.fmi.agile.planner.dto.project.ProjectResponse;
import com.fmi.agile.planner.dto.sprint.SprintResponse;
import com.fmi.agile.planner.dto.sprint.summary.SprintSummaryResponse;
import com.fmi.agile.planner.dto.task.TaskResponse;
import com.fmi.agile.planner.exception.AccessDeniedException;
import com.fmi.agile.planner.exception.DuplicateEntityException;
import com.fmi.agile.planner.exception.EntityNotFoundException;
import com.fmi.agile.planner.exception.InvalidActionException;
import com.fmi.agile.planner.exception.InvalidArgumentException;
import com.fmi.agile.planner.mapper.ProjectMapper;
import com.fmi.agile.planner.mapper.SprintMapper;
import com.fmi.agile.planner.mapper.SprintSummaryMapper;
import com.fmi.agile.planner.mapper.TaskMapper;
import com.fmi.agile.planner.repository.ProjectRepository;
import com.fmi.agile.planner.repository.SprintRepository;
import com.fmi.agile.planner.repository.SprintSummaryRepository;
import com.fmi.agile.planner.repository.TaskRepository;
import com.fmi.agile.planner.service.ProjectService;
import com.fmi.agile.planner.util.AuthUtil;
import com.fmi.agile.planner.util.Constants;
import com.fmi.agile.planner.vo.ProjectStatus;
import com.fmi.agile.planner.vo.SprintStatus;
import com.fmi.agile.planner.vo.UserRole;
import com.fmi.agile.planner.vo.UserStatus;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectServiceImpl implements ProjectService {
  private final AuthUtil authUtil;
  private final ProjectMapper projectMapper;
  private final ProjectRepository projectRepository;
  private final TaskMapper taskMapper;
  private final TaskRepository taskRepository;
  private final SprintRepository sprintRepository;
  private final SprintMapper sprintMapper;
  private final SprintSummaryRepository sprintSummaryRepository;
  private final SprintSummaryMapper sprintSummaryMapper;

  @Override
  public Page<ProjectResponse> getProjects(Pageable pageable) {
    return projectRepository.findAll(pageable).map(projectMapper::toDTO);
  }

  @Override
  public ProjectResponse getProject(Long id) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.PROJECT_ID_NULL);
    }

    Project project = projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
    return projectMapper.toDTO(project);
  }

  @Override
  public Page<TaskResponse> getTasksByProjectId(Long id, Pageable pageable) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.PROJECT_ID_NULL);
    }

    Project project = projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
    return taskRepository.findTasksByProject(project, pageable).map(taskMapper::toDTO);
  }

  @Override
  public ProjectResponse createProject(ProjectRequest projectRequest) {
    if (projectRequest == null) {
      throw new InvalidArgumentException(Constants.PROJECT_REQUEST_NULL);
    } else if (!authUtil.canCreateProject()) {
      throw new AccessDeniedException(Constants.CANNOT_CREATE_PROJECT);
    } else if (projectRepository.existsByName(projectRequest.name())) {
      throw new DuplicateEntityException(String.format(Constants.PROJECT_ALREADY_EXISTS, projectRequest.name()));
    }

    Project project = projectMapper.toEntity(projectRequest);
    validateProjectParticipants(project);

    return projectMapper.toDTO(projectRepository.save(project));
  }

  @Override
  @Transactional
  public ProjectResponse updateProject(Long id, ProjectRequest projectRequest) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.PROJECT_ID_NULL);
    } else if (projectRequest == null) {
      throw new InvalidArgumentException(Constants.PROJECT_REQUEST_NULL);
    }

    Project project = projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
    if (!authUtil.canEditProject(project)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_PROJECT);
    } else if (!project.getName().equals(projectRequest.name()) && projectRepository.existsByName(projectRequest.name())) {
      throw new DuplicateEntityException(String.format(Constants.PROJECT_ALREADY_EXISTS, projectRequest.name()));
    }

    project = projectMapper.updateProjectEntity(project, projectRequest);
    validateProjectParticipants(project);

    return projectMapper.toDTO(projectRepository.save(project));
  }

  private void validateProjectParticipants(Project project) {
    if (project.getLead().getRole() == UserRole.DEVELOPER) {
      throw new InvalidActionException(Constants.PROJECT_LEAD_CANNOT_BE_DEVELOPER);
    } else if (project.getMembers().stream().map(User::getStatus).anyMatch(status -> status != UserStatus.ACTIVE)) {
      throw new InvalidActionException(Constants.PROJECT_MEMBERS_INACTIVE);
    }
  }

  @Override
  public ProjectResponse updateProjectStatus(Long id, ProjectStatus projectStatus) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.PROJECT_ID_NULL);
    } else if (projectStatus == null) {
      throw new InvalidArgumentException(Constants.PROJECT_STATUS_NULL);
    }

    Project project = projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
    if (!authUtil.canEditProject(project)) {
      throw new AccessDeniedException(Constants.CANNOT_EDIT_PROJECT);
    }

    project.setStatus(projectStatus);
    projectRepository.save(project);
    return projectMapper.toDTO(project);
  }

  @Override
  public Page<SprintResponse> getActiveSprints(Long id, Pageable pageable) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.PROJECT_ID_NULL);
    }

    Project project = projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
    return sprintRepository.getSprintsByProjectAndStatus(project, SprintStatus.ACTIVE, pageable).map(sprintMapper::toDTO);
  }

  @Override
  public Page<SprintSummaryResponse> getSprintsSummary(Long id, Pageable pageable) {
    if (id == null) {
      throw new InvalidArgumentException(Constants.PROJECT_ID_NULL);
    }
    Project project = projectRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format(Constants.PROJECT_NOT_FOUND, id)));
    return sprintSummaryRepository.findByProject(project, pageable).map(sprintSummaryMapper::toDTO);
  }
}
