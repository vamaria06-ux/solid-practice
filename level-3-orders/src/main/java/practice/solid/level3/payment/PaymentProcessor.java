package practice.solid.level3;

public interface PaymentProcessor {
    String getCode();
    boolean supportsExpressDelivery();
    boolean charge(String account, int amount);
}
