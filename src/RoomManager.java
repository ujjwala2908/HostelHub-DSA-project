import java.util.*;

public class RoomManager {

    Room[] rooms;

    public RoomManager(int totalRooms,int bedsPerRoom){

        rooms = new Room[totalRooms];

        for(int i = 0; i < totalRooms; i++){
            rooms[i] = new Room(i+1,bedsPerRoom);
        }
    }

    public void displayVacantBeds(){

        for(Room r : rooms){
            r.displayVacantBeds();
        }
    }

    public boolean isBedAvailable(int room,int bed){
        return rooms[room-1].isBedEmpty(bed);
    }

    public void assignStudent(Student s,int room,int bed){

        rooms[room-1].assignBed(s,bed);
        s.assignRoom(room,bed);
    }

    public void freeBed(int room,int bed){
        rooms[room-1].freeBed(bed);
    }

    public void searchRoom(int roomNumber){

        Room r = rooms[roomNumber-1];

        int occupied = r.occupiedBeds();
        int vacant = 3 - occupied;

        System.out.println("\nRoom Number: " + roomNumber);
        System.out.println("Occupied Beds: " + occupied);
        System.out.println("Vacant Beds: " + vacant);

        System.out.println("\nRoommates:");

        r.displayRoommates();
    }

    public void roomMenu(ArrayList<Student> students){

        Scanner sc = new Scanner(System.in);

        int choice;

        do{

            System.out.println("\n--- Room Management ---");
            System.out.println("1 Display Vacant Beds");
            System.out.println("2 Sort Students by Seniors");
            System.out.println("3 Sort Students by Juniors");
            System.out.println("4 Search Room");
            System.out.println("5 Back");

            choice = sc.nextInt();

            switch(choice){

                case 1:
                    displayVacantBeds();
                    break;

                case 2:

                    System.out.println("\nSenior Students:");

                    boolean foundSenior = false;

                    for(Student s : students){

                        if(s.getYear() != 1){

                            s.display();
                            System.out.println();
                            foundSenior = true;
                        }
                    }

                    if(!foundSenior){
                        System.out.println("No senior students found.");
                    }

                    break;

                case 3:

                    System.out.println("\nJunior Students:");

                    boolean foundJunior = false;

                    for(Student s : students){

                        if(s.getYear() == 1){

                            s.display();
                            System.out.println();
                            foundJunior = true;
                        }
                    }

                    if(!foundJunior){
                        System.out.println("No junior students found.");
                    }

                    break;

                case 4:

                    System.out.print("Enter Room Number: ");
                    int room = sc.nextInt();

                    if(room >= 1 && room <= 8){
                        searchRoom(room);
                    }
                    else{
                        System.out.println("Invalid Room Number");
                    }

                    break;

            }

        }while(choice != 5);
    }
}