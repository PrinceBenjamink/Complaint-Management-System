import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Complaint {
    private static int idCounter = 1;
    private int id;
    private String customerName;
    private String category;
    private String description;
    private String priority;
    private String status;
    private String assignedTo;
    private String timestamp;

    public Complaint(String customerName, String category, String description, String priority) {
        this.id = idCounter++;
        this.customerName = customerName;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.status = "Pending";
        this.assignedTo = "Not Assigned";
        this.timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    // Getters and Setters
    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public String getTimestamp() { return timestamp; }

    @Override
    public String toString() {
        return "Complaint ID: " + id +
                "\nCustomer Name: " + customerName +
                "\nCategory: " + category +
                "\nDescription: " + description +
                "\nPriority: " + priority +
                "\nStatus: " + status +
                "\nAssigned To: " + assignedTo +
                "\nTimestamp: " + timestamp + "\n";
    }

    // Convert complaint to a single line for file
    public String toFileString() {
        return id + "|" + customerName + "|" + category + "|" + description + "|" +
                priority + "|" + status + "|" + assignedTo + "|" + timestamp;
    }

    // Create complaint from file line
    public static Complaint fromFileString(String line) {
        String[] parts = line.split("\\|");
        int id = Integer.parseInt(parts[0]);
        String customerName = parts[1];
        String category = parts[2];
        String description = parts[3];
        String priority = parts[4];
        String status = parts[5];
        String assignedTo = parts[6];
        String timestamp = parts[7];

        Complaint c = new Complaint(customerName, category, description, priority);
        c.id = id;
        c.status = status;
        c.assignedTo = assignedTo;
        c.timestamp = timestamp;
        if (id >= idCounter) idCounter = id + 1;
        return c;
    }
}
