/**
 * CSC 300 – Week 1 Assignment: Part 2
 * The Author class represents a book author with a name, email, and gender.
 */
public class Author {

    // Private member variables
    private String name;
    private String email;
    private char gender; // 'm' for male, 'f' for female

    /**
     * Constructor to initialize all fields.
     *
     * @param name   The author's full name
     * @param email  The author's email address
     * @param gender The author's gender ('m' or 'f')
     */
    public Author(String name, String email, char gender) {
        this.name = name;
        this.email = email;
        this.gender = gender;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public char getGender() {
        return gender;
    }

    // ---------- Setters ----------
    // Note: name and gender do not have setters per the assignment spec.

    public void setEmail(String email) {
        this.email = email;
    }

    // ---------- Print ----------

    /**
     * Returns a formatted string describing this author.
     * Format: "name (gender) at email"
     * Example: "Mike (m) at mJones@somewhere.com"
     */
    public String print() {
        return name + " (" + gender + ") at " + email;
    }
}
