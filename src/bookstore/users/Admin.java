package bookstore.users;

import bookstore.manager.OrderManager;

public class Admin extends User {

    public Admin(String userId, String name, String email) {
        super(userId, name, email);
    }

    public void processOrders(OrderManager manager) {
        manager.processNextOrder();
    }

    public void viewStatistics() {
        // No details provided in spec — left intentionally empty
    }

    public void manageInventory() {
        // No details provided in spec — left intentionally empty
    }
}
