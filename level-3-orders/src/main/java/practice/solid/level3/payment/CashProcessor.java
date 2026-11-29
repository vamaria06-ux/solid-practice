package practice.solid.level3;

/**
 * Оплата наличными при получении.
 */
public class CashProcessor implements PaymentProcessor {

    @Override
    public String getCode() {
        return "CASH";
    }

    @Override
    public boolean supportsExpressDelivery() {
        return false;
    }

    @Override
    public boolean charge(String account, int amount) {
        return true;
    }
}
