package bookstore.models;

public class Book {
    private final String bookId;
    private final String title;
    private final String author;
    private final double price;
    private int quantity;

    public Book(String bookId, String title, String author, double price, int quantity) {
        this.bookId = bookId;
        this.title  = title;
        this.author = author;
        this.price  = price;
        this.quantity = quantity;
    }

    public void updateStock(int qty) { this.quantity += qty; }

    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public String getDetails() { return title + " by " + author + " ($" + price + ")"; }

    @Override
    public String toString() {
        return "[" + bookId + "] " + getDetails() + " qty=" + quantity;
    }
}
