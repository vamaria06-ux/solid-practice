package practice.solid.level3.notification;

import practice.solid.level3.Order;

public class SmsNotifier implements OrderNotifier {

    private final SmsGateway smsGateway;

    public SmsNotifier(SmsGateway smsGateway) {
        this.smsGateway = smsGateway;
    }

    @Override
    public void notifyOrderCreated(Order order, boolean express, boolean giftWrap) {
        if (order.customerPhone == null) {
            return;
        }
        if (!order.customerPhone.matches("\\+7\\d{10}")) {
            System.out.println("WARN: некорректный телефон, SMS не отправлено");
            return;
        }
        smsGateway.send(order.customerPhone, "Заказ " + order.id + " оформлен. Сумма " + order.total + " руб.");
    }

    @Override
    public void notifyOrderCancelled(Order order, String refundDetails) {
    }
}
