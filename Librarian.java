import java.util.ArrayList;

class Librarian {
    String name;
    ArrayList<Book> books = new ArrayList<>();

    Librarian(String name) {
        this.name = name;
    }

    void addBook(Book b) {
        books.add(b);
    }

    void removeBook(Book b) {
        books.remove(b);
    }

    void displayBooks() {
        for (Book b : books) {
            b.displayBook();
        }
    }

    Book searchBook(String title) {
        for (Book b : books) {
            if (b.title.equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    void issueBook(Member m, String title) {
        Book b = searchBook(title);

        if (b != null && b.isAvailable()) {
            b.issueBook();
            m.borrowBook(b);
            System.out.println("Book issued: " + title);
        } else {
            System.out.println("Book not available");
        }
    }

    void returnBook(Member m, String title) {
        Book b = searchBook(title);

        if (b != null) {
            b.returnBook();
            m.returnBook(b);
            System.out.println("Book returned: " + title);
        }
    }
}