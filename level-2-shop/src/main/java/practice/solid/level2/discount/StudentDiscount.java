package practice.solid.level2.discount;

public class StudentDiscount implements DiscountPolicy {
    @Override
    public int calculateDiscount(int subtotal) {
        return Math.min(subtotal * 15 / 100, 1000);
    }
}
