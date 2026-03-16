public class Student {

    String name;
    int id;
    String phone;
    int year;
    int roomNumber;
    int bedNumber;

    public Student(String name,int id,String phone,int year){
        this.name=name;
        this.id=id;
        this.phone=phone;
        this.year=year;
    }

    public void assignRoom(int room,int bed){
        roomNumber=room;
        bedNumber=bed;
    }

    public int getId(){
        return id;
    }

    public int getYear(){
        return year;
    }

    public void display(){

        System.out.println("Name: "+name);
        System.out.println("ID: "+id);
        System.out.println("Phone: "+phone);
        System.out.println("Year: "+year);
        System.out.println("Room: "+roomNumber);
        System.out.println("Bed: "+bedNumber);
    }
}