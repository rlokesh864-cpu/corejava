package POJOClass;

import java.util.ArrayList;
import java.util.List;

public class BookDemo {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();

        books.add(new Book("Geethanjali", "Rabindranath Tagore", 1499));

        books.add(new Book("The Song Of Ice&Fire", "JJ.Martin", 1299));

        books.add(new Book("Harry Potter", "J K.Rowling", 999));
        for(Book b : books) {
            System.out.println(b);
        }
    }
}
