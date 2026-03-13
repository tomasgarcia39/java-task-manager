package taskmanager.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import taskmanager.database.DatabaseConnection;

public class TaskDAO {

    // Add Task
    public void addTask(String title) {

        String sql = "INSERT INTO tasks (title, completed) VALUES (?, false)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, title);
            stmt.executeUpdate();

            System.out.println("Task added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // View Tasks
    public void viewTasks() {

        String sql = "SELECT * FROM tasks";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            System.out.println("\nTasks List:");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("title") + " | " +
                        (rs.getBoolean("completed") ? "Completed" : "Pending")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Complete Task
    public void completeTask(int id) {

        String sql = "UPDATE tasks SET completed = true WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Task marked as completed!");
            } else {
                System.out.println("Task not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Delete Task
    public void deleteTask(int id) {

        String sql = "DELETE FROM tasks WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Task deleted!");
            } else {
                System.out.println("Task not found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}	