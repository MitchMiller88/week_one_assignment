/**
 * CSC 300 – Week 1 Assignment: Part 2
 * The Book class represents a book with a name, an Author, and a price.
 * It depends on the Author class.
 */
public class Book {

    // Private member variables
    private String name;
    private Author author; // an instance of the Author class
    private double price;

    /**
     * Constructor to initialize all fields.
     *
     * @param name   The title of the book
     * @param author An Author object representing the book's author
     * @param price  The price of the book
     */
    public Book(String name, Author author, double price) {
        this.name = name;
        this.author = author;
        this.price = price;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public Author getAuthor() {
        return author;
    }

    public double getPrice() {
        return price;
    }

    // ---------- Setters ----------
    // Note: only price has a setter per the assignment spec.

    public void setPrice(double price) {
        this.price = price;
    }

    // ---------- Print ----------

    /**
     * Returns a formatted string describing this book.
     * Format: "book-name by author-name (gender) at email"
     * Reuses Author's print() method for the author portion.
     * Example: "Java Programming by Mike (m) at mJones@somewhere.com"
     */
    public String print() {
        return name + " by " + author.print();
    }
}
