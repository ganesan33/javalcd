import java.util.ArrayList;

public class Admin {

    ArrayList<Member> members = new ArrayList<>();
    ArrayList<Librarian> librarians = new ArrayList<>();

    void addMember(Member m) {
        members.add(m);
    }

    void addLibrarian(Librarian l) {
        librarians.add(l);
    }

    void displayMembers() {
        for (Member m : members) {
            System.out.println(m.memberId + " | " + m.name);
        }
    }

    void displayLibrarians() {
        for (Librarian l : librarians) {
            System.out.println(l.name);
        }
    }

    public static void main(String[] args) {

        Admin admin = new Admin();

        Librarian lib = new Librarian("Suresh");
        admin.addLibrarian(lib);

        Member m1 = new Member(1, "Ganesan");
        admin.addMember(m1);

        Book b1 = new Book(101, "Java", "James", 3);
        Book b2 = new Book(102, "Python", "Guido", 2);

        lib.addBook(b1);
        lib.addBook(b2);

        lib.displayBooks();

        lib.issueBook(m1, "Java");

        m1.showBorrowedBooks();

        lib.returnBook(m1, "Java");

        lib.displayBooks();
    }
}