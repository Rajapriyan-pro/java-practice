
class Book {
    String isbn;
    String title;
    String author;

    static int totalBooks = 0;

    static {
        System.out.println("Library Management System Ready");
    }

    Book(String i, String t, String a) {
        isbn = i;
        title = t;
        author = a;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }

    static void displayTotal() {
        System.out.println("Total Books: " + totalBooks);
    }
}

class Library {
    public static void main(String[] args) {
        Book b1 = new Book("101", "Java", "James");
        Book b2 = new Book("102", "Python", "Guido");
        Book b3 = new Book("103", "C Programming", "Dennis");

        b1.display();
        b2.display();
        b3.display();

        Book.displayTotal();
    }
}
