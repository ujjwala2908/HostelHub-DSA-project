import java.util.*;

public class AllotmentManager {

    public ArrayList<Student> students = new ArrayList<>();
    RoomManager roomManager;
    Scanner sc = new Scanner(System.in);

    public AllotmentManager(RoomManager rm){
        roomManager = rm;
    }

    public void showAllotmentMenu(){

        int choice;

        do{

            System.out.println("\n--- Student Allotment ---");
            System.out.println("1 New Student Allotment");
            System.out.println("2 Existing Student Details");
            System.out.println("3 Transfer Student");
            System.out.println("4 Back");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    newStudent();
                    break;

                case 2:
                    viewStudent();
                    break;

                case 3:
                    transferStudent();
                    break;
            }

        }while(choice != 4);
    }


    private void newStudent(){

        sc.nextLine();   // clear buffer

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("ID: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Year: ");
        int year = sc.nextInt();

        Student s = new Student(name,id,phone,year);

        roomManager.displayVacantBeds();

        int room;

        while(true){

            System.out.print("Choose Room (1-8): ");
            System.out.println("juniors(1-4),seniors(5-8)");
            room = sc.nextInt();

            if(room<=4 && year>=2){
                System.out.println("Senior cannot be in Junior Room. Choose again.");
            }
            else if(room>=5 && year<=1){
                System.out.println("Junior cannot be in Senior Room. Choose again.");
            }
            else{
                break;
            }
        }

        int bed;

        while(true){

            System.out.print("Choose Bed (0-2): ");
            System.out.println("junior(1-4), seniors(5-8)");
            bed = sc.nextInt();

            if(roomManager.isBedAvailable(room,bed)){
                break;
            }
            else{
                System.out.println("Bed already occupied. Choose another bed.");
            }
        }

        roomManager.assignStudent(s,room,bed);
        students.add(s);

        System.out.println("Student Allotted Successfully!");
    }


    private void viewStudent(){

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for(Student s : students){

            if(s.getId() == id){

                System.out.println("\nStudent Details:");
                s.display();
                return;
            }
        }

        System.out.println("Student not found");
    }


    private void transferStudent(){

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();

        for(Student s : students){

            if(s.getId() == id){

                int oldRoom = s.roomNumber;
                int oldBed = s.bedNumber;

                System.out.println("Current Room: " + oldRoom + " Bed: " + oldBed);

                roomManager.displayVacantBeds();

                int room;

                while(true){

                    System.out.print("New Room: ");
                    room = sc.nextInt();

                    if(room<=4 && s.getYear()>=2){
                        System.out.println("Senior cannot go to Junior Room. Choose again.");
                    }
                    else if(room>=5 && s.getYear()<=1){
                        System.out.println("Junior cannot go to Senior Room. Choose again.");
                    }
                    else{
                        break;
                    }
                }

                int bed;

                while(true){

                    System.out.print("New Bed: ");
                    bed = sc.nextInt();

                    if(roomManager.isBedAvailable(room,bed)){
                        break;
                    }
                    else{
                        System.out.println("Bed already occupied.");
                    }
                }

                roomManager.freeBed(oldRoom,oldBed);
                roomManager.assignStudent(s,room,bed);

                System.out.println("Transfer Successful");
                return;
            }
        }

        System.out.println("Student not found");
    }
}