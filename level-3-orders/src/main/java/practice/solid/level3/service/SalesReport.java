package practice.solid.level3;

import practice.solid.level3.storage.OrderReadStore;

public class SalesReport {
    private final OrderReadStore orderStore;

    public SalesReport(OrderReadStore orderStore) {
        this.orderStore = orderStore;
    }

    /** Выручка по всем неотменённым заказам. */
    public int totalRevenue() {
        int sum = 0;
        for (Order order :orderStore.findAllOrders()) {
            if (!"CANCELLED".equals(order.status)) {
                sum += order.total;
            }
        }
        return sum;
    }
}
