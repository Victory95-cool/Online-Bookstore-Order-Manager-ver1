package bookstore.users;

import bookstore.manager.OrderManager;
import bookstore.models.Order;

public class Customer extends User {
    public Customer(String userId, String name, String email) { super(userId, name, email); }

    public boolean placeOrder(OrderManager mgr, Order order) {
        return mgr.placeOrder(order);
    }

    public boolean cancelOrder(OrderManager mgr, String orderId) {
        return mgr.cancelOrder(orderId);
    }

    public Order search(OrderManager mgr, String id) {
        return mgr.searchOrderById(id);
    }
}
