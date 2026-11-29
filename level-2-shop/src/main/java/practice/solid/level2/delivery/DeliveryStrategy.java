package practice.solid.level2.delivery;

import practice.solid.level2.model.Customer;

public interface DeliveryStrategy {
    int calculateCost(double weight, Customer customer);
}
