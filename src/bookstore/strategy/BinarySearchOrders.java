package bookstore.strategy;

import bookstore.models.Order;

import java.util.List;

public class BinarySearchOrders implements SearchingStrategy {
    @Override
    public Order search(List<Order> list, String key) {
        if (list == null || key == null) return null;
        int low = 0, high = list.size() - 1;
        while (low <= high) {
            int mid = (low + high) >>> 1;
            Order mo = list.get(mid);
            if (mo == null) return null;
            int cmp = mo.getOrderId().compareToIgnoreCase(key);
            if (cmp == 0) return mo;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }
}
