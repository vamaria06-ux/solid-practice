package practice.solid.level3.payment;

import java.util.ArrayList;
import java.util.List;

public class SbpPaymentProcessor implements RefundablePayment {

    public static final List<String> TRANSACTIONS = new ArrayList<>();

    @Override
    public String getCode() {
        return "SBP";
    }

    @Override
    public boolean supportsExpressDelivery() {
        return true;
    }

    @Override
    public boolean charge(String phone, int amount) {
        System.out.println("Подключение к шлюзу СБП (НСПК) ...");
        if (phone == null || !phone.matches("\\+7\\d{10}")) {
            return false;
        }
        TRANSACTIONS.add("SBP_CHARGE " + phone + " " + amount);
        return true;
    }

    @Override
    public void refund(String phone, int amount) {
        System.out.println("Возврат через СБП ...");
        TRANSACTIONS.add("SBP_REFUND " + phone + " " + amount);
    }

    @Override
    public String getRefundMessage() {
        return "Средства мгновенно вернутся по СБП.";
    }
}
