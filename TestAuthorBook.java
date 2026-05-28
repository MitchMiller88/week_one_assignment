/**
 * CSC 300 – Week 1 Assignment: Part 2
 * Test program to demonstrate the Author and Book classes.
 *
 * To compile and run:
 *   javac Author.java Book.java TestAuthorBook.java
 *   java TestAuthorBook
 */
public class TestAuthorBook {

    public static void main(String[] args) {

        System.out.println("===== Testing Author Class =====\n");

        // Create Author objects
        Author author1 = new Author("Mike Jones", "mJones@somewhere.com", 'm');
        Author author2 = new Author("Sarah Lee",  "slee@example.com",     'f');

        // Print author information using print()
        System.out.println("Author 1: " + author1.print());
        System.out.println("Author 2: " + author2.print());

        // Test getter methods
        System.out.println("\nAuthor 1 Name  : " + author1.getName());
        System.out.println("Author 1 Email : " + author1.getEmail());
        System.out.println("Author 1 Gender: " + author1.getGender());

        // Test setEmail() setter
        System.out.println("\nUpdating Author 1's email...");
        author1.setEmail("mikeJ@newdomain.com");
        System.out.println("Author 1 (updated): " + author1.print());

        System.out.println("\n===== Testing Book Class =====\n");

        // Create Book objects using the Author objects created above
        Book book1 = new Book("Java Programming Fundamentals", author1, 59.99);
        Book book2 = new Book("Data Structures in Practice",   author2, 74.50);

        // Print book information using print()
        System.out.println("Book 1: " + book1.print());
        System.out.println("Book 2: " + book2.print());

        // Test getter methods
        System.out.println("\nBook 1 Title : " + book1.getName());
        System.out.println("Book 1 Price : $" + book1.getPrice());
        System.out.println("Book 1 Author: " + book1.getAuthor().getName());

        // Test setPrice() setter
        System.out.println("\nUpdating Book 1's price...");
        book1.setPrice(49.99);
        System.out.println("Book 1 new price: $" + book1.getPrice());

        System.out.println("\n===== All tests completed successfully =====");
    }
}
