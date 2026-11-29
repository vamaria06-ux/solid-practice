package practice.solid.level3.storage;

public interface InventoryStore {
    Integer getPrice(String sku);
    int getStock(String sku);
    void setStock(String sku, int quantity);
}