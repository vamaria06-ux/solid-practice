package practice.solid.level2.discount;

public class EmployeeDiscount implements DiscountPolicy {
    @Override
    public int calculateDiscount(int subtotal) {
        return Math.min(subtotal * 30 / 100, 3000);
    }
}
