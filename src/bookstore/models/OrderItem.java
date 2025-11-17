package bookstore.models;

public class OrderItem {
    private final Book book;
    private final int quantity;
    private final double unitPrice;

    public OrderItem(Book book, int quantity) {
        if (book == null) throw new IllegalArgumentException("Book null");
        if (quantity <= 0) throw new IllegalArgumentException("Quantity must be >=1");
        this.book = book;
        this.quantity = quantity;
        this.unitPrice = book.getPrice();
    }

    public double getSubtotal() { return quantity * unitPrice; }
    public Book getBook() { return book; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }

    @Override
    public String toString() {
        return book.getBookId() + " x" + quantity + " = " + getSubtotal();
    }
}
