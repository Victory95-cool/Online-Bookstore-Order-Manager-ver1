package bookstore.strategy;

import bookstore.models.Order;

import java.util.List;

public class LinearSearchOrders implements SearchingStrategy {
    @Override
    public Order search(List<Order> list, String key) {
        if (list == null || key == null) return null;
        for (Order o : list) if (o != null && key.equalsIgnoreCase(o.getOrderId())) return o;
        return null;
    }
}
