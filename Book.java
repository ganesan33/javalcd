class Book {
    int isbn;
    String title;
    String author;
    int quantity;

    Book(int isbn, String title, String author, int quantity) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }

    void displayBook() {
        System.out.println(isbn + " | " + title + " | " + author + " | Qty: " + quantity);
    }

    boolean isAvailable() {
        return quantity > 0;
    }

    void issueBook() {
        if (quantity > 0) {
            quantity--;
        }
    }

    void returnBook() {
        quantity++;
    }
}