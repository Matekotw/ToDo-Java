package com.todoapp.validation;

import com.todoapp.exceptions.CommentLengthExceededException;
import com.todoapp.exceptions.EmptyTaskTitleException;
import com.todoapp.exceptions.InvalidTaskTitleException;

/**
 * Validation rules shared by the add and view dialogs.
 */
public final class TaskValidator {

    private TaskValidator() {
    }

    public static void validateTaskTitle(String title) throws InvalidTaskTitleException, EmptyTaskTitleException {
        if (title == null || title.trim().isEmpty()) {
            throw new EmptyTaskTitleException("Task title cannot be empty or null.");
        }

        if (!title.matches("[a-zA-Z0-9 ]+")) {  // Only allows letters, numbers, and spaces
            throw new InvalidTaskTitleException("Task title contains invalid characters.");
        }
    }

    public static void validateComment(String comment) throws CommentLengthExceededException {
        if (comment.length() > 100) {
            throw new CommentLengthExceededException("Comment length cannot exceed 100 characters.");
        }
    }
}
