import java.util.*;
import java.io.*;

public class ComplaintSystem {
    private static List<Complaint> complaints = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    private static AdminService adminService = new AdminService();
    private static final String FILE_NAME = "complaints.txt";

    public static void main(String[] args) {
        loadComplaints();
        System.out.println("=== Welcome to Complaint Resolution System ===");

        while (true) {
            System.out.println("\n1. User Login");
            System.out.println("2. Admin Login");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    userMenu();
                    break;
                case 2:
                    adminMenu();
                    break;
                case 3:
                    saveComplaints();
                    System.out.println("Exiting system. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void userMenu() {
        System.out.print("Enter your name: ");
        String userName = scanner.nextLine();
        User user = new User(userName, "USER");

        while (true) {
            System.out.println("\n--- User Menu ---");
            System.out.println("1. Register Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Logout");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    registerComplaint(user);
                    break;
                case 2:
                    viewUserComplaints(user);
                    break;
                case 3:
                    System.out.println("Logging out...");
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    private static void adminMenu() {
        System.out.print("Enter admin username: ");
        String adminName = scanner.nextLine();
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        if (adminName.equalsIgnoreCase("admin") && password.equals("admin123")) {
            System.out.println("Admin login successful.");
            while (true) {
                System.out.println("\n--- Admin Menu ---");
                System.out.println("1. View All Complaints");
                System.out.println("2. Assign Complaint");
                System.out.println("3. Update Complaint Status");
                System.out.println("4. Filter Complaints");
                System.out.println("5. Logout");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1:
                        adminService.viewAllComplaints(complaints);
                        break;
                    case 2:
                        adminService.assignComplaint(complaints);
                        break;
                    case 3:
                        adminService.updateStatus(complaints);
                        break;
                    case 4:
                        adminService.filterComplaints(complaints);
                        break;
                    case 5:
                        System.out.println("Logging out...");
                        return;
                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            }
        } else {
            System.out.println("Invalid admin credentials.");
        }
    }

    private static void registerComplaint(User user) {
        System.out.print("Enter complaint category (Service/Product/Billing): ");
        String category = scanner.nextLine();
        System.out.print("Enter complaint description: ");
        String description = scanner.nextLine();
        System.out.print("Enter priority (Low/Medium/High): ");
        String priority = scanner.nextLine();

        Complaint complaint = new Complaint(user.getName(), category, description, priority);
        complaints.add(complaint);
        System.out.println("Complaint registered successfully! Your Complaint ID is: " + complaint.getId());
        saveComplaints();
    }

    private static void viewUserComplaints(User user) {
        System.out.println("\n--- My Complaints ---");
        boolean found = false;
        for (Complaint c : complaints) {
            if (c.getCustomerName().equalsIgnoreCase(user.getName())) {
                System.out.println(c);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No complaints found for " + user.getName());
        }
    }

    private static void loadComplaints() {
        try (Scanner fileScanner = new Scanner(new File(FILE_NAME))) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                Complaint c = Complaint.fromFileString(line);
                complaints.add(c);
            }
        } catch (Exception e) {}
    }

    private static void saveComplaints() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Complaint c : complaints) pw.println(c.toFileString());
        } catch (Exception e) {
            System.out.println("Error saving complaints");
        }
    }
}
