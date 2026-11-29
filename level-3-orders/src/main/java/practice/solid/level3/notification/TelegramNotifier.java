package practice.solid.level3.notification;

import practice.solid.level3.Order;

import java.util.ArrayList;
import java.util.List;

public class TelegramNotifier implements OrderNotifier {

    public static final List<String> SENT = new ArrayList<>();

    @Override
    public void notifyOrderCreated(Order order, boolean express, boolean giftWrap) {
        if (order.customerTelegram == null || order.customerTelegram.isBlank()) {
            return;
        }
        String text = "Заказ " + order.id + " оформлен. Сумма " + order.total + " руб.";
        System.out.println("TELEGRAM -> " + order.customerTelegram + ": " + text);
        SENT.add(order.customerTelegram + ": " + text);
    }

    @Override
    public void notifyOrderCancelled(Order order, String refundDetails) {
        if (order.customerTelegram == null || order.customerTelegram.isBlank()) {
            return;
        }
        String text = "Заказ " + order.id + " отменён. " + refundDetails;
        System.out.println("TELEGRAM -> " + order.customerTelegram + ": " + text);
        SENT.add(order.customerTelegram + ": " + text);
    }
}
