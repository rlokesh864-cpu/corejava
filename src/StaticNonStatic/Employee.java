package StaticNonStatic;

public class Employee {
    static String company = "White wale";
    int id;
    String name;

    void showDetails(int id, String name){
        this.id = id;
        this.name = name;
    }
    void dispaly(){
        System.out.println("ID: " + id + " , Name: " + name + " , Company: " + company);
    }
    public static void main(String[] args) {
        Employee e1 = new Employee();
        e1.showDetails(101, "Lokesh");

        Employee e2 = new Employee();
        e2.showDetails(102,"Karthik");

        e1.dispaly();
        e2.dispaly();
    }

}
