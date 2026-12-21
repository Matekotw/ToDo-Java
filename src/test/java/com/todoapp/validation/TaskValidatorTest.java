package com.todoapp.validation;

import com.todoapp.exceptions.CommentLengthExceededException;
import com.todoapp.exceptions.EmptyTaskTitleException;
import com.todoapp.exceptions.InvalidTaskTitleException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TaskValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"Shopping", "Buy 2 apples", "123", "a"})
    void acceptsLettersDigitsAndSpaces(String title) {
        assertDoesNotThrow(() -> TaskValidator.validateTaskTitle(title));
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {" ", "   ", "\t"})
    void rejectsEmptyTitle(String title) {
        assertThrows(EmptyTaskTitleException.class, () -> TaskValidator.validateTaskTitle(title));
    }

    @ParameterizedTest
    @ValueSource(strings = {"Buy milk!", "a-b", "<script>", "two\nlines"})
    void rejectsTitleWithOtherCharacters(String title) {
        assertThrows(InvalidTaskTitleException.class, () -> TaskValidator.validateTaskTitle(title));
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 100})
    void acceptsCommentUpTo100Characters(int length) {
        assertDoesNotThrow(() -> TaskValidator.validateComment("x".repeat(length)));
    }

    @Test
    void rejectsCommentLongerThan100Characters() {
        assertThrows(CommentLengthExceededException.class,
                () -> TaskValidator.validateComment("x".repeat(101)));
    }
}
