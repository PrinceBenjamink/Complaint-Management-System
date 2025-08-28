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
        scanner.nextLine(); 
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
        System.out.println("Filter by:");
        System.out.println("1. Status");
        System.out.println("2. Priority");
        System.out.println("3. Category");
        System.out.println("4. Assigned To (by staff name)");
        System.out.println("5. Assigned / Not Assigned");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); 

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
            case 4:
                System.out.print("Enter staff name to filter: ");
                String staff = scanner.nextLine();
                for (Complaint c : complaints) {
                    if (c.getAssignedTo() != null && c.getAssignedTo().equalsIgnoreCase(staff)) {
                        System.out.println(c);
                    }
                }
                break;
            case 5:
                System.out.println("1. Show only Assigned complaints");
                System.out.println("2. Show only Not Assigned complaints");
                int subChoice = scanner.nextInt();
                scanner.nextLine();
                for (Complaint c : complaints) {
                    if (subChoice == 1 && c.getAssignedTo() != null && !c.getAssignedTo().equalsIgnoreCase("Unassigned")) {
                        System.out.println(c);
                    } else if (subChoice == 2 && (c.getAssignedTo() == null || c.getAssignedTo().equalsIgnoreCase("Unassigned"))) {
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
