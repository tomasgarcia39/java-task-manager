package taskmanager.main;

import java.util.Scanner;

import taskmanager.dao.TaskDAO;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskDAO taskDAO = new TaskDAO();

        while (true) {

        	System.out.println("\n=== Task Manager ===");
        	System.out.println("1. Add Task");
        	System.out.println("2. View Tasks");
        	System.out.println("3. Complete Task");
        	System.out.println("4. Delete Task");
        	System.out.println("5. Exit");
        	System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

            case 1:
                System.out.print("Enter task title: ");
                String title = scanner.nextLine();
                taskDAO.addTask(title);
                break;

            case 2:
                taskDAO.viewTasks();
                break;

            case 3:
                System.out.print("Enter task ID to complete: ");
                int completeId = scanner.nextInt();
                scanner.nextLine();
                taskDAO.completeTask(completeId);
                break;

            case 4:
                System.out.print("Enter task ID to delete: ");
                int deleteId = scanner.nextInt();
                scanner.nextLine();
                taskDAO.deleteTask(deleteId);
                break;

            case 5:
                System.out.println("Goodbye!");
                scanner.close();
                return;

            default:
                System.out.println("Invalid option.");
        }
        }
    }
}