package com.fmi.agile.planner.util;

public class Constants {

  public static final String CANNOT_SELF_REGISTER_AS_ADMIN = "You cannot self register as an admin.";

  public static final String USER_DEACTIVATED = "User '%s' is deactivated.";
  public static final String TASK_ID_NULL = "Task Id cannot be null";
  public static final String TASK_IDS_NULL = "Task Ids list cannot be null.";
  public static final String TASK_STATUS_NULL = "Task status cannot be null.";
  public static final String TASK_REQUEST_NULL = "Task request cannot be null.";
  public static final String TASK_NOT_FOUND = "Task with Id '%d' cannot be found.";
  public static final String CANNOT_CREATE_USER = "Cannot create users.";
  public static final String CANNOT_EDIT_USER = "Cannot edit the user.";
  public static final String TASK_NOT_PART_OF_PROJECT = "Task '%s' is not part of project '%s'";
  public static final String TASK_ASSIGNEE_INACTIVE = "Task assignee cannot be a user with 'PENDING' or 'DEACTIVATED' status.";
  public static final String TASK_REPOSTER_INACTIVE = "Task reporter cannot be a user with 'PENDING' or 'DEACTIVATED' status.";

  public static final String CANNOT_CREATE_TASK = "User cannot create tasks.";
  public static final String CANNOT_EDIT_TASK = "User cannot edit the task.";
  public static final String CANNOT_DELETE_TASK = "User cannot delete the task.";
  public static final String COMMENT_ID_NULL = "Comment Id cannot be null.";
  public static final String COMMENT_REQUEST_NULL = "Comment request cannot be null.";

  public static final String COMMENT_NOT_FOUND = "Comment with Id '%d' cannot be found.";
  public static final String CANNOT_CREATE_COMMENT = "User cannot create comments.";
  public static final String CANNOT_EDIT_COMMENT = "User cannot edit the comment.";
  public static final String CANNOT_DELETE_COMMENT = "User cannot delete the comment.";

  public static final String PROJECT_ID_NULL = "Project Id cannot be null";
  public static final String PROJECT_NOT_FOUND = "Project with Id '%d' cannot be found.";
  public static final String PROJECT_ALREADY_EXISTS = "Project with name '%s' already exists";
  public static final String PROJECT_STATUS_NULL = "Project status cannot be null.";
  public static final String PROJECT_REQUEST_NULL = "Project request cannot be null.";
  public static final String CANNOT_CREATE_PROJECT = "User cannot create projects.";
  public static final String CANNOT_EDIT_PROJECT = "User cannot edit the project.";
  public static final String PROJECT_LEAD_CANNOT_BE_DEVELOPER = "Project lead cannot be a user with 'DEVELOPER' role.";
  public static final String PROJECT_MEMBERS_INACTIVE = "Project members cannot be a user with 'PENDING' or 'DEACTIVATED' status.";

  public static final String USER_ID_NULL = "User Id cannot be null";
  public static final String USERNAME_NULL_OR_BLANK = "Username cannot be null or blank";
  public static final String USER_NOT_FOUND = "User with Id '%d' cannot be found.";
  public static final String USER_WITH_USERNAME_NOT_FOUND = "User with username '%s' cannot be found.";
  public static final String USER_REQUEST_NULL = "User request cannot be null.";
  public static final String USER_ALREADY_EXISTS = "User with username '%s' already exists";

  public static final String CHANGE_PASSWORD_REQUEST_NULL = "Change password request cannot be null.";
  public static final String PASSWORDS_DO_NOT_MATCH = "Provided current password does not match the actual one.";

  public static final String SPRINT_ID_NULL = "Sprint Id cannot be null";
  public static final String SPRINT_REQUEST_NULL = "Sprint request cannot be null.";
  public static final String START_SPRINT_REQUEST_NULL = "Start sprint request cannot be null.";
  public static final String SPRINT_NOT_FOUND = "Sprint with Id '%d' cannot be found.";
  public static final String CANNOT_CREATE_SPRINT = "User cannot create sprints.";
  public static final String CANNOT_EDIT_SPRINT = "User cannot edit the sprints.";

  public static final String DEFAULT_ADMIN_NAME = "Admin";
  public static final String DEFAULT_ADMIN_USERNAME = "admin";

  public static final String ROLE_PREFIX = "ROLE_";

  public static final String AUTHORIZATION_HEADER = "Authorization";
  public static final String BEARER_PREFIX = "Bearer ";
  public static final int BEARER_TOKEN_BEGIN_INDEX = 7;
  public static final String UNABLE_TO_GET_JWT_TOKEN = "Unable to get JWT token.";
  public static final String EXPIRED_JWT_TOKEN = "JWT token has expired.";
  public static final String WRONG_AUTHENTICATION_TYPE = "Authentication type must be 'Bearer '.";

  public static final String MISSING_OR_MALFORMED_REQUEST_BODY = "Missing or malformed request body.";

  private Constants() {
  }
}
