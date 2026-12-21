package com.todoapp.dto;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TaskListTest {

    private static final LocalDateTime DATE = LocalDateTime.of(2025, 2, 3, 10, 30);

    @TempDir
    Path home;

    private String originalHome;
    private TaskList taskList;

    @BeforeEach
    void useTemporaryHome() {
        originalHome = System.getProperty("user.home");
        System.setProperty("user.home", home.toString());
        taskList = new TaskList();
        taskList.getTasks().clear();  // The list is static, so it is shared between tests
    }

    @AfterEach
    void restoreHome() {
        System.setProperty("user.home", originalHome);
    }

    @Test
    void createsStorageFileOnFirstStart() {
        assertTrue(Files.exists(home.resolve(".todoapp").resolve("tasks.bin")));
    }

    @Test
    void addedTaskSurvivesRestartWithAllFields() {
        TaskDTO task = task("Shopping", "ToDo");
        task.addComment("Remember the bag");
        taskList.addTask(task);

        List<TaskDTO> loaded = restart().getTasks();

        assertEquals(1, loaded.size());
        TaskDTO result = loaded.get(0);
        assertEquals(task.getId(), result.getId());
        assertEquals("Shopping", result.getTitle());
        assertEquals("Description", result.getDescription());
        assertEquals(DATE, result.getDateAdded());
        assertEquals("ToDo", result.getStatus());
        assertEquals(List.of("Remember the bag"), result.getComments());
    }

    @Test
    void updatedTaskSurvivesRestart() {
        TaskDTO task = task("Old", "ToDo");
        taskList.addTask(task);

        TaskDTO edited = restart().getTaskById(task.getId());
        edited.setTitle("New");
        edited.setStatus("Done");
        edited.addComment("Finished");
        taskList.updateTask(edited);

        TaskDTO result = restart().getTaskById(task.getId());
        assertEquals("New", result.getTitle());
        assertEquals("Done", result.getStatus());
        assertEquals(List.of("Finished"), result.getComments());
    }

    @Test
    void removedTaskDoesNotComeBackAfterRestart() {
        TaskDTO kept = task("Kept", "ToDo");
        TaskDTO removed = task("Removed", "ToDo");
        taskList.addTask(kept);
        taskList.addTask(removed);

        taskList.removeTask(removed);

        TaskList reloaded = restart();
        assertEquals(List.of("Kept"), titles(reloaded));
        assertNull(reloaded.getTaskById(removed.getId()));
    }

    @Test
    void sortsTasksByStatus() {
        taskList.addTask(task("Third", "Done"));
        taskList.addTask(task("First", "ToDo"));
        taskList.addTask(task("Second", "InProgress"));

        assertEquals(List.of("First", "Second", "Third"), titles(taskList));
    }

    /** Clears the in-memory list and reads the file again, like a new start of the app. */
    private TaskList restart() {
        taskList.getTasks().clear();
        return new TaskList();
    }

    private static TaskDTO task(String title, String status) {
        return new TaskDTO(title, "Description", DATE, status);
    }

    private static List<String> titles(TaskList list) {
        return list.getTasks().stream().map(TaskDTO::getTitle).toList();
    }
}
