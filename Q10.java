
import java.util.ArrayList;

abstract class LibraryItem {
    int id;
    String title;
    int year;

    static int count = 0;

    LibraryItem() {
        id = 0;
        title = "Not Assigned";
        year = 0;
        count++;
    }

    LibraryItem(int id, String title, int year) {
        this.id = id;
        this.title = title;
        this.year = year;
        count++;
    }

    LibraryItem(LibraryItem obj) {
        id = obj.id;
        title = obj.title;
        year = obj.year;
        count++;
    }

    void display() {
        System.out.println("\nID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Year: " + year);
    }

    abstract double lateFee(int days);
}

class Book extends LibraryItem {
    String author;
    int pages;

    Book() {
        super();
        author = "Not Assigned";
        pages = 0;
    }

    Book(int id, String title, int year,
         String author, int pages) {

        super(id, title, year);

        this.author = author;
        this.pages = pages;
    }

    Book(Book b) {
        super(b);
        author = b.author;
        pages = b.pages;
    }

    void display() {
        super.display();
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
    }

    double lateFee(int days) {
        return days * 2;
    }
}

class ReferenceBook extends Book {
    int edition;
    boolean isRestricted;

    ReferenceBook(int id, String title, int year,
                  String author, int pages,
                  int edition, boolean restricted) {

        super(id, title, year, author, pages);

        this.edition = edition;
        isRestricted = restricted;
    }

    void display() {
        super.display();
        System.out.println("Edition: " + edition);
        System.out.println("Restricted: " + isRestricted);
    }

    double lateFee(int days) {
        // Reference books cannot be borrowed.
        return 0;
    }
}

class Magazine extends LibraryItem {
    int issueNumber;
    String publisher;

    Magazine(int id, String title, int year,
             int issueNumber, String publisher) {

        super(id, title, year);

        this.issueNumber = issueNumber;
        this.publisher = publisher;
    }

    void display() {
        super.display();
        System.out.println("Issue Number: " + issueNumber);
        System.out.println("Publisher: " + publisher);
    }

    double lateFee(int days) {
        return days * 1;
    }
}

public class Q10 {
    public static void main(String[] args) {

        ArrayList<LibraryItem> items = new ArrayList<>();

        items.add(new Book(
            101, "C++ Programming", 2024, "Bjarne", 500
        ));

        items.add(new ReferenceBook(
            102, "Data Structures", 2023,
            "Mark", 400, 2, true
        ));

        items.add(new Magazine(
            103, "Science Today", 2025,
            15, "ABC Publications"
        ));

        System.out.println("LIBRARY ITEM DETAILS");

        for (LibraryItem item : items) {
            item.display();

            System.out.println(
                "Late Fee for 5 Days: Rs. " +
                item.lateFee(5)
            );

            System.out.println("----------------------");
        }

        System.out.println(
            "\nTotal Library Items Created: " +
            LibraryItem.count
        );
    }
}
