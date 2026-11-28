
package com.campusflow.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

import com.campusflow.model.Priority;
import com.campusflow.model.Task;
import com.campusflow.model.TaskStatus;

public class TaskService {

    private final List<Task> tasks = new ArrayList<>();

    private long nextId = 1;


    // CREATE: Create a new task
    public Task createTask(
            String title,
            String subject,
            Priority priority,
            LocalDate dueDate
    ) {

        Task task = new Task(
            nextId,
            title,
            subject,
            priority,
            dueDate
        );

        tasks.add(task);

        nextId++;

        return task;
    }


    // READ: Retrieve all tasks
    public List<Task> getAllTasks() {

        return List.copyOf(tasks);
    }


    // READ: Find an individual task by ID
    public Task getTask(long id) {

        for (Task task : tasks) {

            if (task.getId() == id) {
                return task;
            }
        }

        throw new NoSuchElementException(
            "Task not found"
        );
    }


    // UPDATE: Complete a task
    public void completeTask(long id) {

        Task task = getTask(id);

        task.markCompleted();
    }


    // UPDATE: Change task title
    public void updateTaskTitle(long id, String newTitle) {

        Task task = getTask(id);

        task.updateTitle(newTitle);
    }


    // UPDATE: Change task priority
    public void updateTaskPriority(
            long id,
            Priority newPriority
    ) {

        Task task = getTask(id);

        task.updatePriority(newPriority);
    }


    // READ: Retrieve completed tasks
    public List<Task> getCompletedTasks() {

        List<Task> completed = new ArrayList<>();

        for (Task task : tasks) {

            if (task.getStatus() == TaskStatus.COMPLETED) {

                completed.add(task);

            }
        }

        return List.copyOf(completed);
    }


    // DELETE: Remove a task by ID
    public boolean deleteTask(long id) {

        return tasks.removeIf(
            task -> task.getId() == id
        );
    }

}
