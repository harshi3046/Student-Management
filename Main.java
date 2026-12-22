
import java.util.*;
import java.io.*;

class Complaint {
    int complaintId;
    int studentId;
    String category;
    String description;
    String status;
    ArrayList<String> history = new ArrayList<>();

    Complaint(int id, int sid, String cat, String desc) {
        complaintId = id;
        studentId = sid;
        category = cat;
        description = desc;
        status = "Submitted";
        history.add("Submitted");
    }

    void display() {
        System.out.println("\nComplaint ID: " + complaintId);
        System.out.println("Student ID: " + studentId);
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);
    }
}

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Complaint> complaints = new ArrayList<>();
    static int nextId = 1001;

    static String fileName = "complaints.txt";

    public static void main(String[] args) {

        loadComplaints();

        while (true) {

            System.out.println("\n===== STUDENT GRIEVANCE MANAGEMENT =====");
            System.out.println("1. Submit Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Track Complaint");
            System.out.println("4. View Complaint History");
            System.out.println("5. Admin Login");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    submitComplaint();
                    break;

                case 2:
                    viewComplaints();
                    break;

                case 3:
                    trackComplaint();
                    break;

                case 4:
                    viewHistory();
                    break;

                case 5:
                    adminLogin();
                    break;

                case 6:
                    saveComplaints();
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
    static void submitComplaint() {

        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();
        sc.nextLine();

        System.out.println("\nComplaint Categories:");
        System.out.println("1. Academic");
        System.out.println("2. Hostel");
        System.out.println("3. Transport");
        System.out.println("4. Infrastructure");
        System.out.println("5. Examination");
        System.out.println("6. Other");

        System.out.print("Select category: ");
        int c = sc.nextInt();
        sc.nextLine();

        String category;

        switch (c) {
            case 1: category = "Academic"; break;
            case 2: category = "Hostel"; break;
            case 3: category = "Transport"; break;
            case 4: category = "Infrastructure"; break;
            case 5: category = "Examination"; break;
            case 6: category = "Other"; break;
            default:
                System.out.println("Invalid category!");
                return;
        }

        System.out.print("Enter complaint description: ");
        String desc = sc.nextLine();

        desc = desc.replace("|", "/");

        Complaint obj = new Complaint(nextId, sid, category, desc);

        complaints.add(obj);

        nextId++;

        saveComplaints();

        System.out.println("\nComplaint submitted successfully!");
        System.out.println("Complaint ID: " + obj.complaintId);
    }
    static void viewComplaints() {

        System.out.print("Enter Student ID: ");
        int sid = sc.nextInt();

        boolean found = false;

        for (Complaint c : complaints) {

            if (c.studentId == sid) {
                c.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No complaints found!");
        }
    }

    static void trackComplaint() {

        System.out.print("Enter Complaint ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Complaint c : complaints) {

            if (c.complaintId == id) {

                System.out.println("Complaint ID: " + c.complaintId);
                System.out.println("Current Status: " + c.status);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Complaint not found!");
        }
    }

    static void viewHistory() {

        System.out.print("Enter Complaint ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for (Complaint c : complaints) {

            if (c.complaintId == id) {

                System.out.println("\nComplaint History:");

                for (String h : c.history) {
                    System.out.println("- " + h);
                }

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Complaint not found!");
        }
    }

    static void adminLogin() {

        System.out.print("Enter Admin Password: ");
        int password = sc.nextInt();

        if (password == 1234) {

            System.out.println("\nAdmin Login Successful!");

            System.out.println("\nAll Complaints:");

            for (Complaint c : complaints) {
                c.display();
            }

            System.out.print("\nEnter Complaint ID to update: ");
            int id = sc.nextInt();

            boolean found = false;

            for (Complaint c : complaints) {

                if (c.complaintId == id) {

                    System.out.println("\n1. Under Review");
                    System.out.println("2. Assigned");
                    System.out.println("3. In Progress");
                    System.out.println("4. Resolved");
                    System.out.println("5. Closed");

                    System.out.print("Select new status: ");
                    int s = sc.nextInt();

                    String newStatus;

                    switch (s) {
                        case 1: newStatus = "Under Review"; break;
                        case 2: newStatus = "Assigned"; break;
                        case 3: newStatus = "In Progress"; break;
                        case 4: newStatus = "Resolved"; break;
                        case 5: newStatus = "Closed"; break;

                        default:
                            System.out.println("Invalid status!");
                            return;
                    }

                    c.status = newStatus;
                    c.history.add(newStatus);

                    saveComplaints();

                    System.out.println("Complaint status updated!");

                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Complaint ID not found!");
            }

        } else {
            System.out.println("Incorrect password!");
        }
    }
    static void saveComplaints() {

        try {

            FileWriter fw = new FileWriter(fileName);
            BufferedWriter bw = new BufferedWriter(fw);

            for (Complaint c : complaints) {

                String history = String.join("~", c.history);

                String data = c.complaintId + "|" +
                        c.studentId + "|" +
                        c.category + "|" +
                        c.description + "|" +
                        c.status + "|" +
                        history;

                bw.write(data);
                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {

            System.out.println("Error saving data!");
        }
    }


    static void loadComplaints() {

        try {

            File file = new File(fileName);

            if (!file.exists()) {
                return;
            }

            BufferedReader br = new BufferedReader(
                    new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String data[] = line.split("\\|", -1);

                if (data.length == 6) {

                    int id = Integer.parseInt(data[0]);
                    int sid = Integer.parseInt(data[1]);

                    Complaint c = new Complaint(
                            id, sid, data[2], data[3]);

                    c.status = data[4];

                    c.history.clear();

                    String records[] = data[5].split("~");

                    for (String h : records) {
                        c.history.add(h);
                    }

                    complaints.add(c);

                    if (id >= nextId) {
                        nextId = id + 1;
                    }
                }
            }

            br.close();

        } catch (IOException e) {

            System.out.println("Error loading data!");

        } catch (NumberFormatException e) {

            System.out.println("Invalid data in file!");
        }
    }
}
