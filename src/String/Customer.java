package String;

import java.util.Scanner;

public class Customer {
    private String name;
    private String email;
    private String mobile;
    private String location;
    private String orderDetails;

    public void inputDetails(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter Customer Name: ");
        name = scanner.nextLine();
        System.out.println("Enter Email ID: ");
        email = scanner.nextLine();
        System.out.println("Enter Mobile Number: ");
        mobile = scanner.nextLine();
        System.out.println("Enter Location: ");
        location = scanner.nextLine();
        System.out.println("Enter Order Details: ");
        orderDetails = scanner.nextLine();
        scanner.close();
    }
    public void displayDetails(){
        System.out.println("\n---Customer & Order Information ---");
        System.out.println("Name : " + name);
        System.out.println("Email ID : " + email);
        System.out.println("Mobile No. : " + mobile);
        System.out.println("Location : " + location);
        System.out.println("Order Info : " + orderDetails);
    }
    public static void main(String[] args) {
        Customer customer = new Customer();
        customer.inputDetails();
        customer.displayDetails();
    }
}
