package StaticNonStatic;

public class Student {
    static String college = "SDTN";
    String name;

    void setName(String name){
        this.name = name;
    }
    void displayInfo(){
        System.out.println("Name: " + name + " , College: " + college);
    }
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setName("Lokesh");

        Student s2 = new Student();
        s2.setName("Joshi");

        s1.displayInfo();
        s2.displayInfo();
    }
}
