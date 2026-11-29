class Book {
    int bookId;
    String bookName;
    String author;
    int availableCopies;
    Book(int id, String name, String author, int copies) {
        this.bookId = id;
        this.bookName = name;
        this.author = author;
        this.availableCopies = copies;
    }
    void displayBook() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Book Name: " + bookName);
        System.out.println("Author: " + author);
        System.out.println("Available Copies: " + availableCopies);
    }
}