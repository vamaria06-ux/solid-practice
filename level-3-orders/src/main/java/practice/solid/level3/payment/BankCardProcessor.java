package practice.solid.level3;

import java.util.ArrayList;
import java.util.List;

/**
 * Оплата банковской картой. Вместо настоящего банка записывает операции в список.
 */
public class BankCardProcessor implements RefundablePayment {

    public static final List<String> TRANSACTIONS = new ArrayList<>();

    @Override
    public String getCode() {
        return "CARD";
    }

    @Override
    public boolean supportsExpressDelivery() {
        return true;
    }

    @Override
    public boolean charge(String cardNumber, int amount) {
        System.out.println("Подключение к bank.example.com:443 ...");
        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            return false;
        }
        if (cardNumber.startsWith("0000")) {
            return false; // банк отклонил операцию
        }
        TRANSACTIONS.add("CHARGE *" + cardNumber.substring(12) + " " + amount);
        return true;
    }

    @Override
    public void refund(String cardNumber, int amount) {
        System.out.println("Подключение к bank.example.com:443 ...");
        TRANSACTIONS.add("REFUND *" + cardNumber.substring(12) + " " + amount);
    }
    @Override
    public String getRefundMessage() {
        return "Средства вернутся в течение 3 дней.";
    }
}
