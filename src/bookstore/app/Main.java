package bookstore.app;

import bookstore.external.LocalInventorySystem;
import bookstore.external.MockPaymentGateway;
import bookstore.manager.OrderManager;
import bookstore.models.Book;
import bookstore.models.Order;
import bookstore.models.OrderItem;
import bookstore.strategy.LinearSearchOrders;
import bookstore.strategy.MergeSortBooks;
import bookstore.strategy.SortingStrategy;
import bookstore.strategy.SearchingStrategy;
import bookstore.users.Customer;

import java.util.UUID;

public class Main {
    public static void main(String[] args) {
        // Setup components
        SortingStrategy sorter = new MergeSortBooks();
        SearchingStrategy searcher = new LinearSearchOrders();
        MockPaymentGateway pg = new MockPaymentGateway();
        LocalInventorySystem inv = new LocalInventorySystem();

        // manager with small queue cap to demonstrate full behavior
        OrderManager manager = new OrderManager(2, 4, sorter, searcher, pg, inv);

        // Sample books
        Book bookA = new Book("B001", "Clean Code", "Uncle Bob", 30.0, 2);
        Book bookB = new Book("B002", "Algorithms", "Sedgewick", 45.0, 1);

        // Customer
        Customer alice = new Customer("C001", "Alice", "alice@example.com");

        // Order 1: uses 1xA + 1xB -> should succeed
        Order o1 = new Order(UUID.randomUUID().toString(), alice, "Addr1");
        o1.addItem(new OrderItem(bookA, 1));
        o1.addItem(new OrderItem(bookB, 1));
        System.out.println("Placing order1 -> " + manager.placeOrder(o1));
        System.out.println("Queue size: " + manager.getQueue().size());

        // Order 2: uses 1xA -> should succeed (bookA had 2, now 1 left)
        Order o2 = new Order(UUID.randomUUID().toString(), alice, "Addr2");
        o2.addItem(new OrderItem(bookA, 1));
        System.out.println("Placing order2 -> " + manager.placeOrder(o2));
        System.out.println("Queue size: " + manager.getQueue().size());

        // Order 3: uses 1xA -> should fail (inventory exhausted or queue full)
        Order o3 = new Order(UUID.randomUUID().toString(), alice, "Addr3");
        o3.addItem(new OrderItem(bookA, 1));
        boolean placed3 = manager.placeOrder(o3);
        System.out.println("Placing order3 (expected false) -> " + placed3);
        System.out.println("Queue size: " + manager.getQueue().size());

        // Process one order -> frees queue slot
        manager.processNextOrder();
        System.out.println("Processed one order. Queue size: " + manager.getQueue().size());

        // Try place order3 again -> may succeed if inventory & queue okay
        boolean placed3b = manager.placeOrder(o3);
        System.out.println("Placing order3 after processing -> " + placed3b);
        System.out.println("Queue size: " + manager.getQueue().size());

        // Search for o1
        System.out.println("Searching for order1 -> found? " + (manager.searchOrderById(o1.getOrderId()) != null));

        // Undo last action (undo placed3b if it was pushed)
        System.out.println("Undoing last action...");
        manager.undoLastAction();
        System.out.println("Undo done. allOrders size: " + manager.getAllOrders().size());
    }
}
