package practice.solid.level2.discount;

public class RegularDiscount implements DiscountPolicy {
    @Override
    public int calculateDiscount(int subtotal) {
        return subtotal >= 5000 ? subtotal * 5 / 100 : 0;
    }
}
