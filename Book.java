package session9.btvn;

public class Book {
    private String title;
    private String author;
    private double price;
    public void printInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: " + price);
    }
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }
    public static void main(String[] args) {
        Book book1 = new Book("Java", "James", 100.00);
        Book book2 = new Book("Python", "Guido", 120.00);
        Book book3 = new Book("C++", "Bjarne", 150.00);
        Book[] books = {book1, book2, book3};
        System.out.println("_____LIST OF BOOKS______");
        for (Book book : books) {
            book.printInfo();
            System.out.println();
        }
    }
}
