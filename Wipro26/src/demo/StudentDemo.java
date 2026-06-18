package demo;


class Student {
 
    // Variables (Encapsulation)
    private int id;
    private String name;
 
    // Constructor
    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }
 
    // Setter
    public void setName(String name) {
        this.name = name;
    }
 
    // Getter
    public String getName() {
        return name;
    }
 
    // Method
    public void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);
    }
}
 
public class StudentDemo {
 
    public static void main(String[] args) {
 
        // Create Object
        Student s1 = new Student(101, "Nitheesh");
 
        // Call method
        s1.display();
 
        // Modify using setter
        s1.setName("Rahul");
 
        System.out.println("Updated Name: " + s1.getName());
    }
}
 