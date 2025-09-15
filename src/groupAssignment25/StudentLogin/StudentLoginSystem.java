package groupAssignment25.StudentLogin;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentLoginSystem {
    private static List<User> users = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeUsers();

        System.out.println("=== Student Login System ===");
        User loggedInUser = login();

        if (loggedInUser == null) {
            System.out.println("Maximum login attempts exceeded. Exiting.");
            return;
        }

        if (loggedInUser.getRole().equals("admin")) {
            adminMenu(loggedInUser);
        } else {
            studentMenu(loggedInUser);
        }
    }

    private static void initializeUsers() {
        users.add(new User("admin", "admin123", "admin"));
        for (int i = 1; i <= 9; i++) {
            users.add(new User("student" + i, "pass" + i, "student"));
        }
    }

    private static User login() {
        int attempts = 0;
        while (attempts < 3) {
            System.out.print("Enter username: ");
            String uname = sc.nextLine();
            System.out.print("Enter password: ");
            String pwd = sc.nextLine();

            for (User u : users) {
                if (u.getUsername().equals(uname) && u.getPassword().equals(pwd)) {
                    System.out.println("Login successful. Welcome, " + u.getUsername() + "!");
                    return u;
                }
            }
            attempts++;
            System.out.println("Invalid credentials. Attempts left: " + (3 - attempts));
        }
        return null;
    }

    private static void adminMenu(User admin) {
        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Users");
            System.out.println("2. Add New Student");
            System.out.println("3. Reset Student Password");
            System.out.println("4. Logout");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    viewAllUsers();
                    break;
                case "2":
                    addNewStudent();
                    break;
                case "3":
                    resetStudentPassword();
                    break;
                case "4":
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void studentMenu(User student) {
        while (true) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. View Profile");
            System.out.println("2. Change Password");
            System.out.println("3. Logout");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Your Profile:");
                    System.out.println(student);
                    break;
                case "2":
                    changeOwnPassword(student);
                    break;
                case "3":
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void viewAllUsers() {
        System.out.println("\nAll Users:");
        for (User u : users) {
            System.out.println(u);
        }
    }

    private static void addNewStudent() {
        System.out.print("Enter new student username: ");
        String uname = sc.nextLine();
        System.out.print("Enter password: ");
        String pwd = sc.nextLine();
        users.add(new User(uname, pwd, "student"));
        System.out.println("Student added successfully.");
    }

    private static void resetStudentPassword() {
        System.out.print("Enter student username to reset password: ");
        String uname = sc.nextLine();
        User u = findUserByUsername(uname);
        if (u == null || !u.getRole().equals("student")) {
            System.out.println("Student not found.");
            return;
        }
        System.out.print("Enter new password: ");
        String newPwd = sc.nextLine();
        u.setPassword(newPwd);
        System.out.println("Password reset successfully.");
    }

    private static void changeOwnPassword(User student) {
        System.out.print("Enter current password: ");
        String currPwd = sc.nextLine();
        if (!student.getPassword().equals(currPwd)) {
            System.out.println("Incorrect current password.");
            return;
        }
        System.out.print("Enter new password: ");
        String newPwd = sc.nextLine();
        student.setPassword(newPwd);
        System.out.println("Password changed successfully.");
    }

    private static User findUserByUsername(String uname) {
        for (User u : users) {
            if (u.getUsername().equals(uname)) {
                return u;
            }
        }
        return null;
    }
}
