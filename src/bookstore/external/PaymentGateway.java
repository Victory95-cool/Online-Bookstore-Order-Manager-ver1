package bookstore.external;

import bookstore.models.Order;

public interface PaymentGateway {
    boolean processPayment(Order order);
    boolean refund(Order order);
}
