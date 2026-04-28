import java.util.ArrayList;

class Member {
    int memberId;
    String name;
    ArrayList<Book> borrowedBooks = new ArrayList<>();
    int fine;

    Member(int memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.fine = 0;
    }

    void borrowBook(Book b) {
        borrowedBooks.add(b);
    }

    void returnBook(Book b) {
        borrowedBooks.remove(b);
    }

    void addFine(int amount) {
        fine += amount;
    }

    void payFine(int amount) {
        if (amount <= fine) {
            fine -= amount;
        } else {
            System.out.println("Invalid amount");
        }
    }

    void showBorrowedBooks() {
        for (Book b : borrowedBooks) {
            System.out.println(b.title);
        }
    }
}