
package com.campusflow.model;

import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class TaskTest {

    // =====================================================
    // 1. TASK INITIALIZATION TESTS
    // =====================================================

    @Test
    public void newTaskShouldStartAsPending() {

        // ARRANGE: Create a new task.
        Task task = new Task(
            1,
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 12, 10)
        );

        // ACT:
        // No separate action is required.
        // The constructor initializes the task automatically.

        // ASSERT: Every newly created task should have PENDING status.
        assertEquals(
            TaskStatus.PENDING,
            task.getStatus()
        );
    }


    // =====================================================
    // 2. TASK STATUS TESTS
    // =====================================================

    @Test
    public void markCompletedShouldChangeStatus() {

        // ARRANGE: Create a task with its default PENDING status.
        Task task = new Task(
            1,
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        // ACT: Mark the task as completed.
        task.markCompleted();

        // ASSERT: The task status should change to COMPLETED.
        assertEquals(
            TaskStatus.COMPLETED,
            task.getStatus()
        );
    }


    // =====================================================
    // 3. TASK UPDATE TESTS
    // =====================================================

    @Test
    public void updateTitleShouldChangeTitle() {

        // ARRANGE: Create a task with its original title.
        Task task = new Task(
            1,
            "Learn Java",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 12, 10)
        );

        // ACT: Update the task title.
        task.updateTitle("Title Changed");

        // ASSERT: The updated title should be stored.
        assertEquals(
            "Title Changed",
            task.getTitle()
        );
    }


    // =====================================================
    // 4. INPUT VALIDATION TESTS
    // =====================================================

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectBlankTitle() {

        // ARRANGE & ACT:
        // Attempt to create a task with a blank title.
        // The constructor should reject invalid input.

        new Task(
            1,
            "   ",
            "Programming",
            Priority.HIGH,
            LocalDate.of(2026, 11, 25)
        );

        // ASSERT:
        // JUnit automatically verifies that
        // IllegalArgumentException is thrown.
    }


    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectNullPriority() {

        // ARRANGE & ACT:
        // Attempt to create a task without a priority.
        // Priority is required, so null should be rejected.

        new Task(
            1,
            "Learn Java",
            "Programming",
            null,
            LocalDate.of(2026, 11, 25)
        );

        // ASSERT:
        // JUnit automatically verifies that
        // IllegalArgumentException is thrown.
    }

}
