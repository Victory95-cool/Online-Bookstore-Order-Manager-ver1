package bookstore.external;

import bookstore.models.Book;

public interface InventorySystem {
    boolean checkAvailability(Book book, int requiredQty);
    void updateStock(Book book, int delta);
}
