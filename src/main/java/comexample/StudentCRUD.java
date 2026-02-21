package comexample;

import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    static final String URL = "jdbc:mysql://localhost:3306/testdb";
    static final String USER = "root";
    static final String PASSWORD = "root";

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- STUDENT CRUD MENU ---");
            System.out.println("1. Insert Student");
            System.out.println("2. Display Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number!");
                sc.next();
                continue;
            }

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    insertStudent();
                    break;
                case 2:
                    displayStudents();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
                case 5:
                    System.out.println("Program Ended.");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    // INSERT
    public static void insertStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter ID: ");
            while (!sc.hasNextLong()) {
                System.out.print("Please enter a valid numeric ID: ");
                sc.next();
            }
            long id = sc.nextLong();

            System.out.print("Enter Name: ");
            String name = sc.next();

            System.out.print("Enter Age: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid age: ");
                sc.next();
            }
            int age = sc.nextInt();

            String sql = "INSERT INTO students VALUES (?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setLong(1, id);
            pst.setString(2, name);
            pst.setInt(3, age);

            pst.executeUpdate();
            System.out.println("Inserted Successfully!");

        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Student ID already exists!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DISPLAY
    public static void displayStudents() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            String sql = "SELECT * FROM students";
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            System.out.println("\nID\t\tName\tAge");
            System.out.println("--------------------------------");

            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getLong("id") + "\t" +
                        rs.getString("name") + "\t" +
                        rs.getInt("age")
                );
            }

            if (!found) {
                System.out.println("No records found.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // UPDATE
    public static void updateStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Student ID to Update: ");
            while (!sc.hasNextLong()) {
                System.out.print("Please enter a valid numeric ID: ");
                sc.next();
            }
            long id = sc.nextLong();

            System.out.print("Enter New Name: ");
            String name = sc.next();

            System.out.print("Enter New Age: ");
            while (!sc.hasNextInt()) {
                System.out.print("Please enter a valid age: ");
                sc.next();
            }
            int age = sc.nextInt();

            String sql = "UPDATE students SET name=?, age=? WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setString(1, name);
            pst.setInt(2, age);
            pst.setLong(3, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Updated Successfully!");
            else
                System.out.println("No record found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public static void deleteStudent() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASSWORD)) {

            System.out.print("Enter Student ID to Delete: ");
            while (!sc.hasNextLong()) {
                System.out.print("Please enter a valid numeric ID: ");
                sc.next();
            }
            long id = sc.nextLong();

            String sql = "DELETE FROM students WHERE id=?";
            PreparedStatement pst = con.prepareStatement(sql);
            pst.setLong(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Deleted Successfully!");
            else
                System.out.println("No record found.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}