package practice.solid.level2;

import practice.solid.level2.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class SmsNotifier implements Notifier {

    /** Отправленные SMS (вместо настоящего SMS-шлюза). */
    public final List<String> sent = new ArrayList<>();

    @Override
    public void send(Customer customer, String text) {
        if (customer.getPhone() != null && !customer.getPhone().isEmpty()) {
            System.out.println("SMS -> " + customer.getPhone() + ": " + text);
            sent.add(customer.getPhone() + ": " + text);
        }
    }
}
