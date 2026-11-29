package practice.solid.level3.service;

import practice.solid.level3.payment.PaymentProcessor;

import java.util.List;

public class OrderValidator {

    public String validate(String email, List<String[]> items, PaymentProcessor paymentProcessor, boolean express) {
        if (email == null || !email.matches("[\\w.+-]+@[\\w-]+\\.[\\w.]+")) {
            return "ERROR: Некорректный email";
        }
        if (items == null || items.isEmpty()) {
            return "ERROR: Пустой заказ";
        }
        if (paymentProcessor == null) {
            return "ERROR: Неизвестный способ оплаты";
        }
        if (express && !paymentProcessor.supportsExpressDelivery()) {
            return "ERROR: Экспресс-доставка недоступна для выбранного способа оплаты";
        }
        return null;
    }
}
