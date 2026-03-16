public class Room {

    int roomNumber;
    Student[] beds;

    public Room(int roomNumber,int bedsPerRoom){
        this.roomNumber=roomNumber;
        beds=new Student[bedsPerRoom];
    }

    public boolean isBedEmpty(int bed){
        return beds[bed]==null;
    }

    public void assignBed(Student s,int bed){
        beds[bed]=s;
    }

    public void freeBed(int bed){
        beds[bed]=null;
    }

    public void displayVacantBeds(){

        for(int i=0;i<beds.length;i++){
            if(beds[i]==null){
                System.out.println("Room "+roomNumber+" Bed "+i+" is empty");
            }
        }
    }

    public int occupiedBeds(){

        int count=0;

        for(Student s:beds){
            if(s!=null) count++;
        }

        return count;
    }

    public void displayRoommates(){

        for(Student s:beds){

            if(s!=null){
                s.display();
                System.out.println();
            }
        }
    }
}