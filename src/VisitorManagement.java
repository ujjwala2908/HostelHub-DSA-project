import java.util.*;

public class VisitorManagement {

    private LinkedList<Visitor> visitorList = new LinkedList<>();
    private Scanner sc = new Scanner(System.in);

    public void showVisitorMenu() {

        int choice;

        do {
            System.out.println("\n--- Visitor Logs ---");
            System.out.println("1. Add Visitor");
            System.out.println("2. Visitor History");
            System.out.println("3. Back");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addVisitor();
                    break;

                case 2:
                    showVisitorHistory();
                    break;

                case 3:
                    System.out.println("Returning...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 3);
    }


    private void addVisitor() {

        System.out.print("Enter Visitor Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        Visitor v = new Visitor(name, phone);
        visitorList.add(v);

        System.out.println("Visitor Added Successfully!");
    }


    private void showVisitorHistory() {

        System.out.println("\nVisitor History:");
        for (Visitor v : visitorList) {
            System.out.println(v);
        }
    }
}