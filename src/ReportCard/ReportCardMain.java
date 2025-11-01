package ReportCard;

import java.sql.*;
import java.util.Scanner;

public class ReportCardMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try (Connection conn = DBConnection.getConnection()) {

            while (true) {
                System.out.println("\n===== Student Report Card System =====");
                System.out.println("1. Add New Student");
                System.out.println("2. View All Students");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Roll Number: ");
                        int rollNo = sc.nextInt();

                        System.out.print("Enter number of subjects: ");
                        int subjects = sc.nextInt();

                        double[] marks = new double[subjects];
                        for (int i = 0; i < subjects; i++) {
                            System.out.print("Enter marks for subject " + (i + 1) + ": ");
                            marks[i] = sc.nextDouble();
                        }

                        Student student = new Student(name, rollNo, marks);
                        student.displayReport();

                        String query = "INSERT INTO students (name, rollNo, total, percentage, grade) VALUES (?, ?, ?, ?, ?)";
                        PreparedStatement ps = conn.prepareStatement(query);
                        ps.setString(1, student.getName());
                        ps.setInt(2, student.getRollNo());
                        ps.setDouble(3, student.getTotal());
                        ps.setDouble(4, student.getPercentage());
                        ps.setString(5, String.valueOf(student.getGrade()));
                        ps.executeUpdate();

                        System.out.println("Student record saved successfully!");
                        break;

                    case 2:
                        Statement stmt = conn.createStatement();
                        ResultSet rs = stmt.executeQuery("SELECT * FROM students");

                        System.out.println("\n--- All Student Records ---");
                        while (rs.next()) {
                            System.out.println("ID: " + rs.getInt("id"));
                            System.out.println("Name: " + rs.getString("name"));
                            System.out.println("Roll No: " + rs.getInt("rollNo"));
                            System.out.println("Total: " + rs.getDouble("total"));
                            System.out.println("Percentage: " + rs.getDouble("percentage"));
                            System.out.println("Grade: " + rs.getString("grade"));
                            System.out.println("----------------------------");
                        }
                        break;

                    case 3:
                        System.out.println("Exiting... Goodbye!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice. Try again!");
                }
            }

        } catch (InvalidMarksException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Duplicate roll number not allowed.");
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e);
        } finally {
            sc.close();
        }
    }
}
