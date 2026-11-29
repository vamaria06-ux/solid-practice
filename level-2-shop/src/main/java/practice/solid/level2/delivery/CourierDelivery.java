package practice.solid.level2.delivery;

import practice.solid.level2.model.Customer;

public class CourierDelivery implements DeliveryStrategy {
    @Override
    public int calculateCost(double weight, Customer customer) {
        if (customer.hasFreeCourierDelivery()) {
            return 0;
        }
        int delivery = 300;
        if (weight > 5) {
            delivery += (int) Math.ceil(weight - 5) * 50;
        }
        return delivery;
    }
}
