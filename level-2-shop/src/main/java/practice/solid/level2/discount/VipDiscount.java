package practice.solid.level2.discount;

public class VipDiscount implements DiscountPolicy {
    @Override
    public int calculateDiscount(int subtotal) {
        return subtotal * 10 / 100;
    }
}
