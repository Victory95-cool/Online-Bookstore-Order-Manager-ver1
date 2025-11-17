package bookstore.strategy;

import bookstore.models.Order;

import java.util.List;

public interface SearchingStrategy {
    Order search(List<Order> list, String key);
}
