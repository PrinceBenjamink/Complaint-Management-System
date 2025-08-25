Complaint Management System (Java)

Introduction
The Complaint Management System is a simple Java console-based application designed for beginners to practice Object-Oriented Programming concepts such as classes, objects, encapsulation, and methods. 
This project also demonstrates how to persist data using text files in Java. 
It allows normal users to file complaints and view their history, while administrators can manage complaints, assign them to staff, and update their status.

Project Objective
The objective of this project is to provide a beginner-friendly example of a complaint management workflow that includes:
1. User interaction through console menus.
2. Complaint storage and retrieval using a text file.
3. Role-based operations (User and Admin).
4. Practical implementation of core Java concepts.

Features

User Features
1. File a new complaint with details such as category, priority, and description.
2. Automatically store complaints with a unique ID.
3. View complaint history that includes status and assignment information.

Admin Features
1. View all complaints that users have submitted.
2. Assign complaints to staff members for resolution.
3. Update complaint status (Pending, In Progress, or Resolved).
4. Filter complaints by their current status, category, or priority for better management.

File Handling Features
1. All complaints are saved to a text file named complaints.txt so that records are not lost when the program is stopped.
2. On restarting the program, the system reloads all complaints from the file.
3. File format is simple and line-based. Each complaint is saved in the following format:

   ComplaintID|Category|Priority|Description|Status|AssignedTo

Example:
   1|Network|High|Internet not working|Pending|Unassigned
   2|Electricity|Medium|Power cut in hostel|In Progress|Mr. John

Project Structure
The project consists of four Java files:
1. Complaint.java – Model class representing a complaint object with fields like id, category, priority, description, status, and assigned staff.
2. UserService.java – Handles user-related operations such as filing new complaints and viewing complaint history.
3. AdminService.java – Handles admin-related operations such as viewing complaints, assigning staff, updating status, and filtering complaints.
4. Main.java – The entry point of the program which provides a console-based menu for users and admins.

How the System Works
1. When the program starts, it loads any existing complaints from complaints.txt.
2. Users can choose to log in as User or Admin.
3. If logged in as User:
   a. The user can file a new complaint by providing category, priority, and description.
   b. The complaint is assigned a unique ID and saved into complaints.txt.
   c. The user can also view all complaints they have filed.
4. If logged in as Admin:
   a. The admin can view all complaints in the system.
   b. The admin can assign a complaint to a staff member by entering the complaint ID and staff name.
   c. The admin can update the complaint status.
   d. The admin can filter complaints based on criteria such as status or priority.
5. All operations are reflected in the text file immediately to ensure persistence.

How to Run the Project

Using Command Line
Step 1: Save all four Java files (Complaint.java, UserService.java, AdminService.java, Main.java) in the same folder.
Step 2: Open terminal or command prompt in that folder.
Step 3: Compile the code using:
        javac *.java
Step 4: Run the program using:
        java Main

Using an IDE (Eclipse, IntelliJ, NetBeans)
1. Create a new Java project.
2. Add all four Java files in the src folder.
3. Run Main.java.

Sample Run

Welcome to Complaint Management System
1. User
2. Admin
3. Exit
Enter your choice: 1

User Menu
1. File a new complaint
2. View complaint history
3. Back
Enter your choice: 1
Enter category: Network
Enter priority (High/Medium/Low): High
Enter description: Internet not working
Complaint filed successfully with ID: 1

User Menu
1. File a new complaint
2. View complaint history
3. Back
Enter your choice: 2
Complaints:
ID: 1 | Category: Network | Priority: High | Description: Internet not working | Status: Pending | AssignedTo: Unassigned

Returning to Main Menu...

Admin Menu
1. View all complaints
2. Assign complaint to staff
3. Update complaint status
4. Filter complaints
5. Back
Enter your choice: 1
All Complaints:
ID: 1 | Category: Network | Priority: High | Description: Internet not working | Status: Pending | AssignedTo: Unassigned

Admin Menu
Enter your choice: 2
Enter Complaint ID to assign: 1
Enter staff name: Mr. John
Complaint assigned successfully!

Admin Menu
Enter your choice: 3
Enter Complaint ID to update: 1
Enter new status (Pending/In Progress/Resolved): In Progress
Complaint updated successfully!

All changes are saved to complaints.txt

Benefits of This Project
1. Beginner-friendly and easy to understand.
2. Demonstrates practical use of classes and objects.
3. Shows how to persist data using file handling.
4. Simple modular design with separate files for model, user service, admin service, and main application.
5. Can be extended to use advanced concepts such as databases and GUI later.

Author
Developed by Prince Benjamin K
For learning purposes in Java programming, file handling, and object-oriented concepts.
