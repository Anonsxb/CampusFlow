
package com.campusflow.service;

import org.junit.Test;

import java.time.LocalDate;
import java.util.NoSuchElementException;

import com.campusflow.model.Priority;
import com.campusflow.model.Task;
import com.campusflow.model.TaskStatus;

import static org.junit.Assert.*;

public class TaskServiceTest {

    // =====================================================
    // 1. TASK RETRIEVAL TESTS
    // =====================================================

    @Test
    public void shouldFindTaskById() {

        // ARRANGE: Create a service and a task.
        TaskService service = new TaskService();

        Task task = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 12, 10)
        );

        // ACT: Retrieve the task using its ID.
        Task foundTask = service.getTask(task.getId());

        // ASSERT: Both references should point to the same object.
        // assertSame() verifies object identity, not just equal values.
        assertSame(task, foundTask);
    }


    @Test(expected = NoSuchElementException.class)
    public void shouldThrowWhenTaskNotFound() {

        // ARRANGE: Create an empty service.
        TaskService service = new TaskService();

        // ACT & ASSERT:
        // An exception should be thrown when searching for an unknown ID.
        service.getTask(999);
    }


    // =====================================================
    // 2. TASK ID GENERATION TEST
    // =====================================================

    @Test
    public void shouldGenerateSequentialTaskIds() {

        // ARRANGE: Create a service and two tasks.
        TaskService service = new TaskService();

        Task task1 = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        Task task2 = service.createTask(
            "Practice DSA",
            "Programming",
            Priority.MEDIUM,
            LocalDate.of(2026, 11, 26)
        );

        // ASSERT: IDs should increase sequentially.
        assertEquals(1L, task1.getId());
        assertEquals(2L, task2.getId());
    }


    // =====================================================
    // 3. TASK COMPLETION TESTS
    // =====================================================

    @Test
    public void shouldCompleteTask() {

        // ARRANGE: Create a task with its default status.
        TaskService service = new TaskService();

        Task task = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        // ACT: Mark the task as completed.
        service.completeTask(task.getId());

        // ASSERT: The task status should change to COMPLETED.
        assertEquals(TaskStatus.COMPLETED, task.getStatus());
    }


    @Test
    public void completedTaskShouldRemainInCollection() {

        // ARRANGE: Create a task.
        TaskService service = new TaskService();

        Task task = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        // ACT: Complete the task.
        service.completeTask(task.getId());

        // ASSERT: Completing a task should not remove it from the collection.
        assertEquals(1, service.getAllTasks().size());

        // The task should still have COMPLETED status.
        assertEquals(TaskStatus.COMPLETED, task.getStatus());
    }


    @Test
    public void shouldReturnOnlyCompletedTasks() {

        // ARRANGE: Create two tasks.
        TaskService service = new TaskService();

        Task task1 = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        Task task2 = service.createTask(
            "Practice DSA",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 27)
        );

        // ACT: Complete only the first task.
        service.completeTask(task1.getId());

        // ASSERT: Only completed tasks should be returned.
        assertEquals(1, service.getCompletedTasks().size());

        // The completed task must be included.
        assertTrue(service.getCompletedTasks().contains(task1));

        // The pending task must not be included.
        assertFalse(service.getCompletedTasks().contains(task2));
    }


    // =====================================================
    // 4. TASK UPDATE TESTS
    // =====================================================

    @Test
    public void shouldUpdateTaskTitle() {

        // ARRANGE: Create a task with its original title.
        TaskService service = new TaskService();

        Task task = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        // ACT: Update the task title.
        service.updateTaskTitle(task.getId(), "newTitle");

        // ASSERT: The task should contain the updated title.
        assertEquals("newTitle", task.getTitle());
    }


    @Test
    public void shouldUpdateTaskPriority() {

        // ARRANGE: Create a task with HIGH priority.
        TaskService service = new TaskService();

        Task task = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );
    
        // ACT: Change its priority to LOW.
        service.updateTaskPriority(task.getId(), Priority.LOW);

        // ASSERT: The new priority should be stored.
        assertEquals(Priority.LOW, task.getPriority());
    }


    // =====================================================
    // 5. TASK DELETION TESTS
    // =====================================================

    @Test
    public void shouldDeleteTask() {

        // ARRANGE: Create a task that will be deleted.
        TaskService service = new TaskService();

        Task task = service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        // ACT: Delete the task using its ID.
        boolean result = service.deleteTask(task.getId());

        // ASSERT: Deletion should return true.
        assertTrue(result);

        // The deleted task should no longer exist in the collection.
        assertFalse(service.getAllTasks().contains(task));
    }


    @Test
    public void shouldReturnFalseWhenDeletingMissingTask() {

        // ARRANGE: Create a service without any tasks.
        TaskService service = new TaskService();

        // ACT: Try deleting a task that does not exist.
        boolean result = service.deleteTask(999);

        // ASSERT: Deletion should return false.
        assertFalse(result);
    }


    // =====================================================
    // 6. COLLECTION PROTECTION TEST
    // =====================================================

    @Test(expected = UnsupportedOperationException.class)
    public void getAllTasksShouldReturnUnmodifiableList() {

        // ARRANGE: Create a service and add a task.
        TaskService service = new TaskService();

        service.createTask(
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 12, 10)
        );

        // ACT & ASSERT:
        // Attempting to modify the returned list should throw
        // UnsupportedOperationException.
        service.getAllTasks().clear();
    }

}
