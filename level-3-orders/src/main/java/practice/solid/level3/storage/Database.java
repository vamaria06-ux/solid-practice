package practice.solid.level3;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * "База данных" магазина. Пока хранит всё в памяти.
 */
public class Database implements DataStore {

    private final Map<String, Order> orders = new LinkedHashMap<>();

    /** Очищает базу. Нужно для тестов. */
    public void clear() {
        orders.clear();
    }

    @Override
    public void saveOrder(Order order) {
        System.out.println("SQL: INSERT INTO orders VALUES ('" + order.id + "', ...)");
        orders.put(order.id, order);
    }

    @Override
    public Order findOrder(String id) {
        System.out.println("SQL: SELECT * FROM orders WHERE id = '" + id + "'");
        return orders.get(id);
    }

    @Override
    public List<Order> findAllOrders() {
        System.out.println("SQL: SELECT * FROM orders");
        return new ArrayList<>(orders.values());
    }

    @Override
    public void deleteOrder(String id) {
        orders.remove(id);
    }

}
