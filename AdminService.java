import java.util.*;

public class AdminService {
    private Scanner scanner = new Scanner(System.in);

    public void viewAllComplaints(List<Complaint> complaints) {
        if (complaints.isEmpty()) {
            System.out.println("No complaints found.");
        } else {
            System.out.println("==== All Complaints ====");
            for (Complaint c : complaints) {
                System.out.println(c);
            }
        }
    }

    public void assignComplaint(List<Complaint> complaints) {
        System.out.print("Enter Complaint ID to assign: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        Complaint complaint = findComplaintById(complaints, id);
        if (complaint != null) {
            System.out.print("Enter staff name to assign: ");
            String staff = scanner.nextLine();
            complaint.setAssignedTo(staff);
            System.out.println("Complaint ID " + id + " assigned to " + staff);
        } else {
            System.out.println("Complaint not found.");
        }
    }

    public void updateStatus(List<Complaint> complaints) {
        System.out.print("Enter Complaint ID to update status: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        Complaint complaint = findComplaintById(complaints, id);
        if (complaint != null) {
            System.out.println("Current Status: " + complaint.getStatus());
            System.out.print("Enter new status (Pending / In Progress / Resolved): ");
            String status = scanner.nextLine();
            complaint.setStatus(status);
            System.out.println("Status updated successfully.");
        } else {
            System.out.println("Complaint not found.");
        }
    }

    public void filterComplaints(List<Complaint> complaints) {
        System.out.println("Filter by: 1. Status  2. Priority  3. Category");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        switch (choice) {
            case 1:
                System.out.print("Enter status to filter: ");
                String status = scanner.nextLine();
                for (Complaint c : complaints) {
                    if (c.getStatus().equalsIgnoreCase(status)) {
                        System.out.println(c);
                    }
                }
                break;
            case 2:
                System.out.print("Enter priority to filter: ");
                String priority = scanner.nextLine();
                for (Complaint c : complaints) {
                    if (c.getPriority().equalsIgnoreCase(priority)) {
                        System.out.println(c);
                    }
                }
                break;
            case 3:
                System.out.print("Enter category to filter: ");
                String category = scanner.nextLine();
                for (Complaint c : complaints) {
                    if (c.getCategory().equalsIgnoreCase(category)) {
                        System.out.println(c);
                    }
                }
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }

    private Complaint findComplaintById(List<Complaint> complaints, int id) {
        for (Complaint c : complaints) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }
}
