package practice.solid.level3.storage;

import practice.solid.level3.Order;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class CsvDataStore implements DataStore {

    private final Path filePath;

    public CsvDataStore(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public void saveOrder(Order order) {
        List<Order> all = findAllOrders();
        all.removeIf(o -> o.id.equals(order.id));
        all.add(order);
        writeAll(all);
    }

    @Override
    public Order findOrder(String id) {
        return findAllOrders().stream()
                .filter(o -> o.id.equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Order> findAllOrders() {
        List<Order> result = new ArrayList<>();
        if (!Files.exists(filePath)) {
            return result;
        }
        try {
            for (String line : Files.readAllLines(filePath, StandardCharsets.UTF_8)) {
                if (line.isBlank() || line.startsWith("id;")) {
                    continue;
                }
                String[] p = line.split(";", -1);
                Order o = new Order();
                o.id = p[0];
                o.customerEmail = p[1];
                o.total = Integer.parseInt(p[2]);
                o.paymentType = p[3];
                o.paymentAccount = p[4];
                o.status = p[5];
                o.createdAt = new Date();
                for (String itemPair : p[6].split(",")) {
                    if (!itemPair.isBlank()) {
                        String[] kv = itemPair.split(":");
                        o.items.put(kv[0], Integer.parseInt(kv[1]));
                    }
                }
                result.add(o);
            }
        } catch (IOException e) {
            throw new RuntimeException("Ошибка чтения CSV-файла заказов", e);
        }
        return result;
    }

    @Override
    public void deleteOrder(String id) {
        List<Order> all = findAllOrders();
        all.removeIf(o -> o.id.equals(id));
        writeAll(all);
    }

    private void writeAll(List<Order> orders) {
        List<String> lines = new ArrayList<>();
        lines.add("id;email;total;paymentType;account;status;items");
        for (Order o : orders) {
            List<String> itemTokens = new ArrayList<>();
            o.items.forEach((sku, qty) -> itemTokens.add(sku + ":" + qty));
            lines.add(String.join(";",
                    o.id,
                    o.customerEmail == null ? "" : o.customerEmail,
                    String.valueOf(o.total),
                    o.paymentType,
                    o.paymentAccount == null ? "" : o.paymentAccount,
                    o.status,
                    String.join(",", itemTokens)
            ));
        }
        try {
            Files.write(filePath, lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи CSV-файла заказов", e);
        }
    }
}
