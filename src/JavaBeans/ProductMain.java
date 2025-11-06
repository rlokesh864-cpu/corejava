package JavaBeans;

public class ProductMain {
    public static void main(String[] args) {
        Product p1 = new Product();
        p1.setid(477);
        p1.setName("Laptop");
        p1.setPrice(77000);

        Product p2 = new Product(389, "Mobile", 42000);

        System.out.println("Product 1: " + p1.getName() + " - " + p1.getPrice());
        System.out.println("Product 2: " + p2.getName() + " - " + p2.getPrice());
    }
}
