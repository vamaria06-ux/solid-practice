package practice.solid.level2.delivery;

import practice.solid.level2.model.Customer;

public class PickupDelivery implements DeliveryStrategy {
    @Override
    public int calculateCost(double weight, Customer customer) {
        return 0;
    }
}
