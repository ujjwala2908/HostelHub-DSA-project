public class Visitor {

    private String name;
    private String phone;

    // Constructor
    public Visitor(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    // Getters (optional but good practice)
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    // toString method for printing visitor details
    @Override
    public String toString() {
        return "Visitor Name: " + name + ", Phone: " + phone;
    }
}