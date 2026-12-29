package com.fmi.agile.planner.exception;

public class DuplicateEntityException extends RuntimeException {
  public DuplicateEntityException(String message) {
    super(message);
  }

  public DuplicateEntityException(String message, Throwable cause) {
    super(message, cause);
  }
}
