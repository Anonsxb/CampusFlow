
package com.campusflow;

import com.campusflow.model.Task;
import com.campusflow.model.Priority;
import com.campusflow.service.TaskService;

import java.time.LocalDate;

public class App {

    public static void main(String[] args) {

        TaskService service = new TaskService();

        // Create tasks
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
       
        // Display all tasks
        System.out.println("ALL TASKS");

        for (Task task : service.getAllTasks()) {
            System.out.println(
                task.getId() + " - " +
                task.getTitle() + " - " +
                task.getStatus()
            );
        } 

        

        // Complete task 1
        service.completeTask(task1.getId());

        System.out.println("\nCOMPLETED TASKS");

        for (Task task : service.getCompletedTasks()) {
            System.out.println(task.getTitle());
        }

        // Update task 2
        service.updateTaskTitle(
            task2.getId(),
            "Practice Java DSA"
        );

        // Delete task 2
        boolean deleted = service.deleteTask(task2.getId());

        System.out.println("\nDeleted: " + deleted);

        System.out.println(
            "Remaining tasks: " + service.getAllTasks().size()
        );
    }
}
