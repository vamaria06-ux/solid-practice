package practice.solid.level3.notification;

import practice.solid.level3.Order;

import java.util.Map;

public class EmailNotifier implements OrderNotifier {

    private final SmtpMailServer mailServer;

    public EmailNotifier(SmtpMailServer mailServer) {
        this.mailServer = mailServer;
    }

    @Override
    public void notifyOrderCreated(Order order, boolean express, boolean giftWrap) {
        StringBuilder body = new StringBuilder();
        body.append("Здравствуйте!\n\n");
        body.append("Ваш заказ ").append(order.id).append(" оформлен.\n\n");
        for (Map.Entry<String, Integer> e : order.items.entrySet()) {
            body.append("- ").append(e.getKey()).append(" x ").append(e.getValue()).append("\n");
        }
        body.append("\nИтого: ").append(order.total).append(" руб.\n");
        if (express) {
            body.append("Доставка: экспресс\n");
        }
        if (giftWrap) {
            body.append("Подарочная упаковка: да\n");
        }
        mailServer.send(order.customerEmail, "Заказ " + order.id, body.toString());
    }

    @Override
    public void notifyOrderCancelled(Order order, String refundDetails) {
        String body = "Ваш заказ " + order.id + " отменён. " + refundDetails;
        mailServer.send(order.customerEmail, "Заказ " + order.id + " отменён", body);
    }
}
