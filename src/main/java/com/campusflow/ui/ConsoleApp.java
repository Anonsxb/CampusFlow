
package com.campusflow.ui;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;

import com.campusflow.model.Priority;
import com.campusflow.model.Task;
import com.campusflow.service.TaskService;

public class ConsoleApp {

    private final Scanner scanner = new Scanner(System.in);

    private final TaskService taskService = new TaskService();




    private String readRequiredText(String prompt){

        while(true){
            String input = readInput(prompt);

            if(!input.isBlank()){
                return input;
            }

            System.out.println(
            "This field cannot be empty. Try again."
            ); 

          
        }

    
    }



    // Read input from the user
    private String readInput(String prompt) {

        System.out.print(prompt);

        return scanner.nextLine().trim();
    }


    // Read task ID
    private long readTaskId() {

        while (true) {

            String input = readInput("Enter task ID: ");

            try {

                long id = Long.parseLong(input);

                if (id <= 0) {

                    System.out.println(
                        "ID must be a positive number."
                    );

                    continue;
                }

                return id;

            } catch (NumberFormatException e) {

                System.out.println(
                    "Invalid ID. Please enter a valid number."
                );
            }
        }
    }


    // Read and convert priority
    private Priority readPriority() {

        while(true){

            String input = readInput(
                "Enter priority (LOW/MEDIUM/HIGH): "
            );


            try{

                return Priority.valueOf(input.toUpperCase(Locale.ROOT));


            } catch(IllegalArgumentException e) {


                System.out.println(
                    "Invalid priority. Choose LOW, MEDIUM or HIGH."
                );

            }
        }
        
    }



    private LocalDate readDueDate(){

        while(true){


            String input = readInput("Enter due date (YYYY-MM-DD): ");

            try{


                return LocalDate.parse(input);

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Invalid date. Use YYYY-MM-DD."
                );

            }


        }

    }


    // Display main menu
    private void displayMenu() {

        System.out.println();

        System.out.println("==============================");
        System.out.println("          CAMPUSFLOW");
        System.out.println("==============================");

        System.out.println("1. Add a new task");
        System.out.println("2. View all tasks");
        System.out.println("3. View completed tasks");
        System.out.println("4. Complete a task");
        System.out.println("5. Update task title");
        System.out.println("6. Update task priority");
        System.out.println("7. Delete a task");
        System.out.println("0. Exit");

        System.out.println("==============================");
    }


    // Add a new task
    private void addTask() {

        String title = readRequiredText(
            "Enter task title: "
        );

        String subject = readRequiredText(
            "Enter subject: "
        );

        Priority priority = readPriority();

        LocalDate dueDate = readDueDate();

        Task task = taskService.createTask(
            title,
            subject,
            priority,
            dueDate
        );

        System.out.println(
            "Task created successfully! ID: " + task.getId()
        );
    }



    // Display one task
    private void displayTask(Task task) {

        System.out.println("------------------------------");

        System.out.println("ID: " + task.getId());
        System.out.println("Title: " + task.getTitle());
        System.out.println("Subject: " + task.getSubject());
        System.out.println("Priority: " + task.getPriority());
        System.out.println("Status: " + task.getStatus());
        System.out.println("Due Date: " + task.getDueDate());

        System.out.println("------------------------------");
    }


    // Display all tasks
    private void displayAllTasks() {

        List<Task> tasks = taskService.getAllTasks();

        if (tasks.isEmpty()) {

            System.out.println("No tasks found.");

            return;
        }

        System.out.println("\n========== ALL TASKS ==========");

        for (Task task : tasks) {

            displayTask(task);
        }
    }


    // Display completed tasks
    private void displayCompletedTasks() {

        List<Task> tasks = taskService.getCompletedTasks();

        if (tasks.isEmpty()) {

            System.out.println("No completed tasks.");

            return;
        }

        System.out.println("\n======= COMPLETED TASKS =======");

        for (Task task : tasks) {

            displayTask(task);
        }
    }


    // Complete a task
    private void completeTask() {

        long id = readTaskId();

        taskService.completeTask(id);

        System.out.println(
            "Task completed successfully!"
        );
    }


    // Update task title
    private void updateTaskTitle() {

        long id = readTaskId();

        String newTitle =  readRequiredText(
            "Enter task title: "
        );

      

        taskService.updateTaskTitle(id, newTitle);

        System.out.println(
            "Task title updated successfully!"
        );
    }


    // Update task priority
    private void updateTaskPriority() {

        long id = readTaskId();

        Priority priority = readPriority();

        taskService.updateTaskPriority(id, priority);

        System.out.println(
            "Task priority updated successfully!"
        );
    }


    // Delete a task
    private void deleteTask() {

        long id = readTaskId();

        boolean deleted = taskService.deleteTask(id);

        if (deleted) {

            System.out.println(
                "Task deleted successfully!"
            );

        } else {

            System.out.println(
                "Task not found."
            );
        }
    }


    // Handle menu selection
    private void processChoice(String choice) {

        switch (choice) {

            case "1":
                addTask();
                break;

            case "2":
                displayAllTasks();
                break;

            case "3":
                displayCompletedTasks();
                break;

            case "4":
                completeTask();
                break;

            case "5":
                updateTaskTitle();
                break;

            case "6":
                updateTaskPriority();
                break;

            case "7":
                deleteTask();
                break;

            default:
                System.out.println(
                    "Invalid option. Please try again."
                );
        }
    }


    // Main application loop
    public void run() {

        boolean running = true;

        System.out.println("\nWelcome to CampusFlow!");

        while (running) {

            displayMenu();

            String choice = readInput(
                "Enter your choice: "
            );

            if (choice.equals("0")) {

                System.out.println("Goodbye!");

                running = false;

                continue;
            }

            try {

                processChoice(choice);

            } catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid number."
                );

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Invalid date. Use YYYY-MM-DD."
                );

            } catch (NoSuchElementException e) {

                System.out.println(
                    "Task not found."
                );

            } catch (IllegalArgumentException e) {

                System.out.println(
                    "Invalid input: " + e.getMessage()
                );
            }
        }
    }

}
