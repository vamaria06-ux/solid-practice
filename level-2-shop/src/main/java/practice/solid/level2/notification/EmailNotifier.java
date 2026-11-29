package practice.solid.level2;

import practice.solid.level2.model.Customer;

import java.util.ArrayList;
import java.util.List;

public class EmailNotifier implements Notifier {

    /** Отправленные письма (вместо настоящего почтового сервера). */
    public final List<String> sent = new ArrayList<>();

    @Override
    public void send(Customer customer, String text) {
        if (customer.getEmail() != null && !customer.getEmail().isEmpty()) {
            System.out.println("EMAIL -> " + customer.getEmail() + ": " + text);
            sent.add(customer.getEmail() + ": " + text);
        }
    }
}
