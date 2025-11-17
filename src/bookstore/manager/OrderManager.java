package bookstore.manager;

import bookstore.external.InventorySystem;
import bookstore.external.PaymentGateway;
import bookstore.models.Book;
import bookstore.models.Order;
import bookstore.models.OrderItem;
import bookstore.models.OrderStatus;
import bookstore.models.PaymentStatus;
import bookstore.strategy.SearchingStrategy;
import bookstore.strategy.SortingStrategy;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

public class OrderManager {
    private final CircularQueue queue;
    private final ArrayStack undoStack;
    private SortingStrategy sorter;
    private SearchingStrategy searcher;
    private final PaymentGateway paymentGateway;
    private final InventorySystem inventorySystem;
    private final List<Order> allOrders = new ArrayList<>();

    public OrderManager(int queueCap, int undoCap,
                        SortingStrategy sorter,
                        SearchingStrategy searcher,
                        PaymentGateway pg,
                        InventorySystem inv) {
        this.queue = new CircularQueue(queueCap);
        this.undoStack = new ArrayStack(undoCap);
        this.sorter = sorter;
        this.searcher = searcher;
        this.paymentGateway = pg;
        this.inventorySystem = inv;
    }

    public boolean placeOrder(Order order) {
        if (order == null) throw new IllegalArgumentException("order null");
        // Validate per-item quantity
        for (OrderItem it : order.getItems()) {
            if (!inventorySystem.checkAvailability(it.getBook(), it.getQuantity())) {
                return false;
            }
        }
        // Process payment
        boolean success = paymentGateway.processPayment(order);
        if (!success) {
            order.setPaymentStatus(PaymentStatus.FAILED);
            return false;
        }
        order.setPaymentStatus(PaymentStatus.PAID);
        // Deduct stock
        for (OrderItem it : order.getItems()) inventorySystem.updateStock(it.getBook(), -it.getQuantity());
        // Enqueue
        try {
            queue.enqueue(order);
        } catch (IllegalStateException ex) {
            // rollback: restock and refund
            for (OrderItem it : order.getItems()) inventorySystem.updateStock(it.getBook(), it.getQuantity());
            paymentGateway.refund(order);
            order.setPaymentStatus(PaymentStatus.REFUNDED);
            return false;
        }
        // add to list
        allOrders.add(order);
        // push undo action
        Runnable undo = () -> {
            // refund + restock + remove from allOrders
            paymentGateway.refund(order);
            order.setPaymentStatus(PaymentStatus.REFUNDED);
            for (OrderItem it : order.getItems()) inventorySystem.updateStock(it.getBook(), it.getQuantity());
            synchronized (allOrders) {
                Iterator<Order> iter = allOrders.iterator();
                while (iter.hasNext()) {
                    Order o = iter.next();
                    if (o.getOrderId().equals(order.getOrderId())) { iter.remove(); break; }
                }
            }
            order.updateStatus(OrderStatus.CANCELLED);
        };
        try { undoStack.push(undo); } catch (IllegalStateException e) { /* ignore for demo */ }
        order.updateStatus(OrderStatus.PENDING);
        return true;
    }

    public void processNextOrder() {
        Order o = queue.dequeue();
        if (o == null) return;
        o.updateStatus(OrderStatus.PROCESSING);
        // simulate processing
        o.updateStatus(OrderStatus.COMPLETED);
    }

    public boolean cancelOrder(String id) {
        Order found = null;
        for (Order o : allOrders) if (o.getOrderId().equalsIgnoreCase(id)) { found = o; break; }
        if (found == null) return false;
        // restock and refund
        for (OrderItem it : found.getItems()) inventorySystem.updateStock(it.getBook(), it.getQuantity());
        paymentGateway.refund(found);
        found.updateStatus(OrderStatus.CANCELLED);
        synchronized (allOrders) { allOrders.remove(found); }
        return true;
    }

    public void undoLastAction() {
        Runnable r = undoStack.pop();
        if (r != null) r.run();
    }

    public Order searchOrderById(String id) { return searcher == null ? null : searcher.search(allOrders, id); }

    public void sortBooksInOrdersByPrice() {
        // For demo: sort the books inside each order (if needed)
        Comparator<Book> cmps = Comparator.comparingDouble(Book::getPrice);
        // nothing used here directly; we have SortingStrategy for Book lists (not shown here)
    }

    public void setSortingStrategy(SortingStrategy s) { this.sorter = s; }
    public void setSearchingStrategy(SearchingStrategy s) { this.searcher = s; }
    public CircularQueue getQueue() { return queue; }
    public List<Order> getAllOrders() { return new ArrayList<>(allOrders); }
}
