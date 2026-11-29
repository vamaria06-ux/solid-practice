package practice.solid.level3.service;

import practice.solid.level3.storage.InventoryStore;

import java.util.Map;

public class OrderPricingService {

    public int calculateTotal(Map<String, Integer> orderItems, InventoryStore inventory,
                              boolean express, boolean giftWrap) {
        int total = 0;
        for (Map.Entry<String, Integer> entry : orderItems.entrySet()) {
            total += inventory.getPrice(entry.getKey()) * entry.getValue();
        }
        if (total > 10000) {
            total = total - total * 5 / 100;
        }
        if (express) {
            total += 500;
        }
        if (giftWrap) {
            total += 150;
        }
        return total;
    }
}

