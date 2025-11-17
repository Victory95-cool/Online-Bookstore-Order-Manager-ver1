package bookstore.external;

import bookstore.models.Order;

public class MockPaymentGateway implements PaymentGateway {
    @Override public boolean processPayment(Order order) {
        // Simulate success always
        return true;
    }
    @Override public boolean refund(Order order) { return true; }
}
