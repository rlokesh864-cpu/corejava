package POJOClass;

public class StudentDemo {
    public static void main(String[] args) {
        Student s = new Student(477, "Lokesh", 78);
        
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Marks: " + s.getMarks());

        s.getMarks(89);
        System.out.println("Updated Marks: " + s.getMarks());
    }
}
