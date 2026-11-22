class Book {
    int bookId;
    String title;
    String author;
    double price;

    static int totalBooks = 0;

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;

        totalBooks++;
    }

    void display() {
        System.out.println("Book ID : " + bookId);
        System.out.println("Title   : " + title);
        System.out.println("Author  : " + author);
        System.out.printf("Price   : Rs. %.2f%n", price);
    }

    void search(int id) {
        if (bookId == id) {
            display();
        } else {
            System.out.println("Book ID not found.");
        }
    }

    void search(String searchTitle) {
        if (title.equalsIgnoreCase(searchTitle)) {
            display();
        } else {
            System.out.println("Book Title not found.");
        }
    }

    Book costlierBook(Book other) {
        return (this.price >= other.price) ? this : other;
    }
}

public class BookDemo {
    public static void main(String[] args) {

        Book b1 = new Book(101, "Java Basics", "James", 450.00);
        Book b2 = new Book(102, "Data Structures", "Mark", 600.00);
        Book b3 = new Book(103, "Computer Networks", "Andrew", 550.00);

        System.out.println("--- All Books ---");

        b1.display();
        System.out.println();

        b2.display();
        System.out.println();

        b3.display();

        System.out.println("\n--- Search by Book ID ---");
        b2.search(102);

        System.out.println("\n--- Search by Title ---");
        b1.search("Java Basics");

        System.out.println("\n--- Costlier Book ---");

        Book costlier = b1.costlierBook(b2);
        costlier.display();

        System.out.println("\nTotal books created: " + Book.totalBooks);

        System.out.println("Name: Preetham V");
        System.out.println("USN : 1BM26CS537-T");
    }
}