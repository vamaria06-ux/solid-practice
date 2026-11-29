package practice.solid.level2.delivery;

import practice.solid.level2.model.Customer;

public class ParcelLockerDelivery implements DeliveryStrategy {
    @Override
    public int calculateCost(double weight, Customer customer) {
        if (weight > 10.0) {
            throw new IllegalArgumentException("Доставка в постамат недоступна для посылок тяжелее 10 кг");
        }
        return 150;
    }
}
