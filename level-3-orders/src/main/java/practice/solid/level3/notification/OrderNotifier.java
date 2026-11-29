package practice.solid.level3;

public interface OrderNotifier {
    void notifyOrderCreated(Order order, boolean express, boolean giftWrap);
    void notifyOrderCancelled(Order order, String refundDetails);
}
