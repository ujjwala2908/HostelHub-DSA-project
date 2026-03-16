import java.util.*;

public class Main {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        RoomManager roomManager = new RoomManager(8,3);
        AllotmentManager allotmentManager = new AllotmentManager(roomManager);
        ComplaintManager complaintManager = new ComplaintManager();
        VisitorManagement visitorManagement = new VisitorManagement();

        int choice;

        do{

            System.out.println("\n===== HOSTELHUB SYSTEM =====");
            System.out.println("1 Room Management");
            System.out.println("2 Student Allotment");
            System.out.println("3 Complaint Management");
            System.out.println("4 Visitor Logs");
            System.out.println("5 Exit");
            System.out.println("enter choice: ");
            choice = sc.nextInt();

            switch(choice){

                case 1:
                    roomManager.roomMenu(allotmentManager.students);
                    break;

                case 2:
                    allotmentManager.showAllotmentMenu();
                    break;

                case 3:
                    complaintManager.showComplaintMenu();
                    break;

                case 4:
                    visitorManagement.showVisitorMenu();
                    break;
            }

        }while(choice!=5);
    }
}