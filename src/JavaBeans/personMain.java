package JavaBeans;

public class personMain {
    public static void main(String[] args) {
        Person p =new Person();
        p.setName("Lokesh");
        p.setAge(25);

        System.out.println("Name: " + p.getName());
        System.out.println("Age: " + p.getAge());
    }
}

