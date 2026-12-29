package com.fmi.agile.planner.util;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import com.fmi.agile.planner.domain.Comment;
import com.fmi.agile.planner.domain.Project;
import com.fmi.agile.planner.domain.Sprint;
import com.fmi.agile.planner.domain.Task;
import com.fmi.agile.planner.domain.User;
import com.fmi.agile.planner.vo.UserRole;
import com.fmi.agile.planner.vo.UserStatus;

@Component
public class AuthUtil {

  public User getLoggedUser() {
    SecurityContext context = SecurityContextHolder.getContext();
    Authentication authentication = context.getAuthentication();
    if (authentication != null) {
      Object principal = authentication.getPrincipal();
      if (principal instanceof User user) {
        return user;
      }
    }
    return null;
  }

  public boolean canCreateUser() {
    User loggedUser = getLoggedUser();
    if (loggedUser == null) {
      return true;
    }

    return loggedUser.getRole() == UserRole.ADMIN && loggedUser.getStatus() == UserStatus.ACTIVE;
  }

  public boolean canEditUser(User user) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null) {
      return false;
    }

    if (loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.equals(user)) {
      return true;
    }

    return user.getRole() == UserRole.ADMIN && loggedUser.getRole() == UserRole.ADMIN;
  }

  public boolean canCreateProject() {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    }

    return loggedUser.getRole() == UserRole.ADMIN || loggedUser.getRole() == UserRole.PROJECT_MANAGER;
  }

  public boolean canEditProject(Project project) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.getRole() == UserRole.ADMIN) {
      return true;
    }

    return (loggedUser.getRole() == UserRole.PROJECT_MANAGER && (project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser)));
  }

  public boolean canModifySprint(Sprint sprint) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.getRole() == UserRole.ADMIN) {
      return true;
    }

    Project project = sprint.getProject();
    return (loggedUser.getRole() == UserRole.PROJECT_MANAGER && (project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser)));
  }

  public boolean canAddAndRemoveTasksFromSprint(Sprint sprint) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.getRole() == UserRole.ADMIN) {
      return true;
    }

    Project project = sprint.getProject();
    return project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser);
  }

  public boolean canUpdateTask(Task task) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.getRole() == UserRole.ADMIN) {
      return true;
    }

    Project project = task.getProject();
    return project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser);
  }

  public boolean canCreateComment(Comment comment) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.getRole() == UserRole.ADMIN) {
      return true;
    }

    Project project = comment.getTask().getProject();
    return project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser);
  }

  public boolean canEditComment(Comment comment) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    }

    Project project = comment.getTask().getProject();
    return comment.getUser().equals(loggedUser) && (project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser));
  }

  public boolean canDeleteComment(Comment comment) {
    User loggedUser = getLoggedUser();
    if (loggedUser == null || loggedUser.getStatus() != UserStatus.ACTIVE) {
      return false;
    } else if (loggedUser.getRole() == UserRole.ADMIN) {
      return true;
    }

    Project project = comment.getTask().getProject();
    return comment.getUser().equals(loggedUser) && (project.getLead().equals(loggedUser) || project.getMembers().contains(loggedUser));
  }
}

