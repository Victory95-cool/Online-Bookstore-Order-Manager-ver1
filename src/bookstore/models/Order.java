package bookstore.models;

import bookstore.users.Customer;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final String orderId;
    private final Customer customer;
    private final LocalDateTime orderDate;
    private final String shippingAddress;
    private List<OrderItem> orderItems = new ArrayList<>();
    private OrderStatus orderStatus = OrderStatus.PENDING;
    private PaymentStatus paymentStatus = PaymentStatus.UNPAID;
    private double totalAmount = 0.0;

    public Order(String orderId, Customer customer, String shippingAddress) {
        this.orderId = orderId;
        this.customer = customer;
        this.shippingAddress = shippingAddress;
        this.orderDate = LocalDateTime.now();
    }

    public void addItem(OrderItem item) {
        orderItems.add(item);
        calculateTotal();
    }

    public void removeItem(OrderItem item) {
        orderItems.remove(item);
        calculateTotal();
    }

    public double calculateTotal() {
        totalAmount = orderItems.stream().mapToDouble(OrderItem::getSubtotal).sum();
        return totalAmount;
    }

    public void updateStatus(OrderStatus s) { this.orderStatus = s; }
    public void setPaymentStatus(PaymentStatus ps) { this.paymentStatus = ps; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public PaymentStatus getPaymentStatus() { return paymentStatus; }
    public String getOrderId() { return orderId; }
    public List<OrderItem> getItems() { return orderItems; }
    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return "Order{" + orderId + ", total=" + totalAmount + ", status=" + orderStatus + ", payment=" + paymentStatus + "}";
    }
}
