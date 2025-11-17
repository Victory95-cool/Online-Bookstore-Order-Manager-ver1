package bookstore.external;

import bookstore.models.Book;

public class LocalInventorySystem implements InventorySystem {
    @Override public boolean checkAvailability(Book book, int requiredQty) {
        if (book == null) return false;
        return book.getQuantity() >= requiredQty;
    }
    @Override public void updateStock(Book book, int delta) {
        if (book == null) return;
        book.updateStock(delta);
    }
}
