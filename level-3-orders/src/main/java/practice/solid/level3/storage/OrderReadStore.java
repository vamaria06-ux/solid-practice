package practice.solid.level3.storage;

import practice.solid.level3.Order;

import java.util.List;

public interface OrderReadStore {
    Order findOrder(String id);
    List<Order> findAllOrders();
}
