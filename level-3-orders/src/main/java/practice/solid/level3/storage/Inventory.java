package practice.solid.level3;

import java.util.HashMap;
import java.util.Map;

/**
 * Склад: цены и остатки товаров.
 */
public class Inventory implements InventoryStore{

    private final Map<String, Integer> prices = new HashMap<>();
    private final Map<String, Integer> stock = new HashMap<>();

    public Inventory() {
        reset();
    }

    /** Восстанавливает начальные остатки. Нужно для тестов. */
    public void reset() {
        prices.clear();
        stock.clear();
        add("BOOK-1", 1200, 10);
        add("PEN-1", 50, 100);
        add("LAMP-1", 3500, 3);
        add("CHAIR-1", 9000, 2);
    }

    private void add(String sku, int price, int quantity) {
        prices.put(sku, price);
        stock.put(sku, quantity);
    }

    @Override
    public Integer getPrice(String sku) {
        return prices.get(sku);
    }

    @Override
    public int getStock(String sku) {
        return stock.getOrDefault(sku, 0);
    }

    @Override
    public void setStock(String sku, int quantity) {
        stock.put(sku, quantity);
    }
}
