import java.util.*;

public class ComplaintManager {

    private Queue<Complaint> normalQueue = new LinkedList<>();
    private PriorityQueue<Complaint> urgentQueue =
            new PriorityQueue<>(Comparator.comparingInt(Complaint::getPriority).reversed());

    private LinkedList<Complaint> complaintHistory = new LinkedList<>();
    private Stack<String> actionStack = new Stack<>();

    private Scanner sc = new Scanner(System.in);


    public void showComplaintMenu() {

        int choice;

        do {
            System.out.println("\n--- Complaint Management ---");
            System.out.println("1. Register Complaint");
            System.out.println("2. Resolve Complaint");
            System.out.println("3. Display Pending Complaints");
            System.out.println("4. Display Complaint History");
            System.out.println("5. Back");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerComplaint();
                    break;

                case 2:
                    resolveComplaint();
                    break;

                case 3:
                    displayPendingComplaints();
                    break;

                case 4:
                    displayComplaintHistory();
                    break;

                case 5:
                    System.out.println("Returning...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);
    }


    private void registerComplaint() {

        System.out.print("Enter Complaint ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Complaint Description: ");
        String desc = sc.nextLine();

        System.out.print("Enter Priority (1 = Normal, 2 = Urgent): ");
        int priority = sc.nextInt();
        sc.nextLine();

        Complaint c = new Complaint(id, desc, priority);

        if (priority == 2) {
            urgentQueue.add(c);
        } else {
            normalQueue.add(c);
        }

        actionStack.push("Complaint Registered: " + id);

        System.out.println("Complaint Registered Successfully!");
    }


    private void resolveComplaint() {

        Complaint resolved = null;

        if (!urgentQueue.isEmpty()) {
            resolved = urgentQueue.poll();
        } else if (!normalQueue.isEmpty()) {
            resolved = normalQueue.poll();
        }

        if (resolved != null) {
            complaintHistory.add(resolved);
            actionStack.push("Complaint Resolved: " + resolved.getComplaintId());
            System.out.println("Complaint Resolved Successfully!");
        } else {
            System.out.println("No complaints to resolve.");
        }
    }


    private void displayPendingComplaints() {

        System.out.println("\nNormal Complaints:");
        for (Complaint c : normalQueue) {
            System.out.println(c);
        }

        System.out.println("\nUrgent Complaints:");
        for (Complaint c : urgentQueue) {
            System.out.println(c);
        }
    }


    private void displayComplaintHistory() {

        System.out.println("\nResolved Complaints:");
        for (Complaint c : complaintHistory) {
            System.out.println(c);
        }
    }
}