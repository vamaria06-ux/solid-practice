package practice.solid.level2;

import practice.solid.level2.model.Customer;

/**
 * Отправка уведомлений покупателю.
 */
public interface Notifier {
    void send(Customer customer, String text);
}
