package practice.solid.level3;

import practice.solid.level3.notification.*;
import practice.solid.level3.payment.*;
import practice.solid.level3.service.OrderPricingService;
import practice.solid.level3.service.OrderValidator;
import practice.solid.level3.service.SalesReport;
import practice.solid.level3.storage.CsvDataStore;
import practice.solid.level3.storage.DataStore;
import practice.solid.level3.storage.Inventory;
import practice.solid.level3.storage.InventoryStore;

import java.nio.file.Path;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        InventoryStore inventory = new Inventory();
        DataStore csvStore = new CsvDataStore(
                Path.of("orders_level3.csv")
        );

        List<PaymentProcessor> processors = List.of(
                new BankCardProcessor(),
                new WalletProcessor(),
                new CashProcessor(),
                new SbpPaymentProcessor()
        );

        List<OrderNotifier> notifiers = List.of(
                new EmailNotifier(new SmtpMailServer()),
                new SmsNotifier(new SmsGateway()),
                new TelegramNotifier()
        );

        OrderManager manager = new OrderManager(
                inventory,
                csvStore,
                processors,
                notifiers,
                new OrderValidator(),
                new OrderPricingService()
        );

        String order1 = manager.processOrder(
                "ivan@example.com",
                List.of(
                        new String[]{"BOOK-1", "2"},
                        new String[]{"PEN-1", "5"}
                ),
                "SBP",
                "+79991112233",
                true,
                true,
                "+79991112233",
                "@ivan_tg"
        );

        System.out.println("Оплата СБП: " + order1 + "\n");

        String order2 = manager.processOrder(
                "anna@example.com",
                List.<String[]>of(new String[]{"CHAIR-1", "1"}),
                "WALLET",
                "W-100",
                false,
                false,
                null,
                null
        );

        System.out.println("Оплата кошельком: " + order2 + "\n");

        String cashError = manager.processOrder(
                "petr@example.com",
                List.<String[]>of(new String[]{"LAMP-1", "1"}),
                "CASH",
                null,
                true,
                false,
                null,
                null
        );

        System.out.println("Экспресс за наличные: " + cashError + "\n");

        SalesReport report = new SalesReport(csvStore);

        System.out.println("Выручка до отмены: "
                + report.totalRevenue() + " руб.");

        System.out.println("Отмена заказа СБП: "
                + manager.cancelOrder(order1));

        System.out.println("Выручка после отмены: "
                + report.totalRevenue() + " руб.\n");

        String cardOrder = manager.processOrder(
                "card@example.com",
                List.<String[]>of(new String[]{"BOOK-1", "1"}),
                "CARD",
                "1234567890123456",
                false,
                false,
                null,
                null
        );

        System.out.println("Оплата картой: " + cardOrder);
        System.out.println("Отмена: " + manager.cancelOrder(cardOrder));
        System.out.println(BankCardProcessor.TRANSACTIONS);
        System.out.println();

        String cashOrder = manager.processOrder(
                "cash@example.com",
                List.<String[]>of(new String[]{"LAMP-1", "1"}),
                "CASH",
                null,
                false,
                false,
                null,
                null
        );

        System.out.println("Оплата наличными: " + cashOrder);
        System.out.println("Отмена: " + manager.cancelOrder(cashOrder));

        System.out.println("Повторная отмена: "
                + manager.cancelOrder(cashOrder));
        System.out.println();

        String walletError = manager.processOrder(
                "wallet@example.com",
                List.<String[]>of(new String[]{"CHAIR-1", "1"}),
                "WALLET",
                "W-200",
                false,
                false,
                null,
                null
        );

        System.out.println("Недостаточно денег: " + walletError);

        String stockError = manager.processOrder(
                "buyer@example.com",
                List.<String[]>of(new String[]{"BOOK-1", "100"}),
                "CARD",
                "1234567890123456",
                false,
                false,
                null,
                null
        );

        System.out.println("Недостаточно товара: " + stockError);

        DataStore reopenedStore = new CsvDataStore(
                Path.of("orders_level3.csv")
        );

        System.out.println("\n===== ЗАКАЗЫ ИЗ CSV =====");

        for (Order order : reopenedStore.findAllOrders()) {
            System.out.println(order.id + " | "
                    + order.status + " | "
                    + order.total + " руб.");
        }

        System.out.println("\n===== ОСТАТКИ =====");

        System.out.println("BOOK-1: " + inventory.getStock("BOOK-1"));
        System.out.println("PEN-1: " + inventory.getStock("PEN-1"));
        System.out.println("LAMP-1: " + inventory.getStock("LAMP-1"));
        System.out.println("CHAIR-1: " + inventory.getStock("CHAIR-1"));

        System.out.println("\nИтоговая выручка: "
                + report.totalRevenue() + " руб.");
    }
}