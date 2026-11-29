package practice.solid.level3;

/**
 * Хранилище данных магазина.
 */
public interface DataStore extends OrderReadStore {

    void saveOrder(Order order);

    void deleteOrder(String id);
}
