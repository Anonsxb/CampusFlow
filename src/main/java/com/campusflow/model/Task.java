
package com.campusflow.model;

import java.time.LocalDate;

public class Task {

    // Fields
    private final long id;

    private String title;
    private String subject;
    private Priority priority;
    private TaskStatus status;
    private LocalDate dueDate;


    // Constructor
    public Task(long id, String title, String subject,
                Priority priority, LocalDate dueDate) {

        // Validation
        if (id <= 0) {
            throw new IllegalArgumentException(
                "ID must be positive"
            );
        }

        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException(
                "Title cannot be empty"
            );
        }

        if (subject == null || subject.isBlank()) {
            throw new IllegalArgumentException(
                "Subject cannot be empty"
            );
        }

        if (priority == null) {
            throw new IllegalArgumentException(
                "Priority cannot be null"
            );
        }

        if (dueDate == null) {
            throw new IllegalArgumentException(
                "Due date cannot be null"
            );
        }

        // Initialization
        this.id = id;
        this.title = title;
        this.subject = subject;
        this.priority = priority;
        this.dueDate = dueDate;

        this.status = TaskStatus.PENDING;
    }


    // Getters
    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public Priority getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }


    // Update methods
    public void updateTitle(String newTitle) {

        if (newTitle == null || newTitle.isBlank()) {
            throw new IllegalArgumentException(
                "Title cannot be empty"
            );
        }

        this.title = newTitle;
    }

    public void updatePriority(Priority newPriority) {

        if (newPriority == null) {
            throw new IllegalArgumentException(
                "Priority cannot be null"
            );
        }

        this.priority = newPriority;
    }


    // Status methods
    public void markCompleted() {

        this.status = TaskStatus.COMPLETED;

    }

    

}
