import java.util.concurrent.atomic.AtomicInteger;

public class Complaint {
    private static AtomicInteger idCounter = new AtomicInteger(1000);

    private int id;
    private String customerName;
    private String category;
    private String description;
    private String priority;
    private String status;
    private String assignedTo;

    public Complaint(String customerName, String category, String description, String priority) {
        this.id = idCounter.getAndIncrement();
        this.customerName = customerName;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.status = "Pending";
        this.assignedTo = "Unassigned";
    }

    public Complaint(int id, String customerName, String category, String description,
                     String priority, String status, String assignedTo) {
        this.id = id;
        this.customerName = customerName;
        this.category = category;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.assignedTo = assignedTo;
        if (id >= idCounter.get()) {
            idCounter.set(id + 1);
        }
    }

    public int getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getCategory() { return category; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getAssignedTo() { return assignedTo; }

    public void setStatus(String status) { this.status = status; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    @Override
    public String toString() {
        return "Complaint ID: " + id +
               "\nCustomer: " + customerName +
               "\nCategory: " + category +
               "\nDescription: " + description +
               "\nPriority: " + priority +
               "\nStatus: " + status +
               "\nAssigned To: " + assignedTo +
               "\n-------------------------";
    }

    public String toFileString() {
        return id + "|" + customerName + "|" + category + "|" + description + "|" 
               + priority + "|" + status + "|" + assignedTo;
    }

    public static Complaint fromFileString(String line) {
        String[] parts = line.split("\\|");
        if (parts.length < 7) return null;
        int id = Integer.parseInt(parts[0]);
        return new Complaint(id, parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]);
    }
}
