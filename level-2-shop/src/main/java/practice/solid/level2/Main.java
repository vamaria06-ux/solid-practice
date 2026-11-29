package practice.solid.level2;

import practice.solid.level2.delivery.CourierDelivery;
import practice.solid.level2.delivery.ParcelLockerDelivery;
import practice.solid.level2.discount.StudentDiscount;
import practice.solid.level2.discount.VipDiscount;
import practice.solid.level2.model.Customer;
import practice.solid.level2.model.DigitalProduct;
import practice.solid.level2.model.PhysicalProduct;
import practice.solid.level2.model.Product;
import practice.solid.level2.notification.EmailNotifier;
import practice.solid.level2.notification.Notifier;
import practice.solid.level2.notification.SmsNotifier;
import practice.solid.level2.notification.TelegramNotifier;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Checkout checkout = new Checkout();

        Notifier email = new EmailNotifier();
        Notifier sms = new SmsNotifier();
        Notifier telegram = new TelegramNotifier();

        Customer student = new Customer(
                "Иван Студент",
                "ivan@edu.ru",
                "+79991112233",
                "@ivan_student",
                new StudentDiscount(),
                false
        );

        List<Product> basket1 = List.of(
                new PhysicalProduct("Учебник", 4000, 1.5),
                new DigitalProduct("Видеокурс", 6000)
        );

        checkout.checkout(student, basket1, new ParcelLockerDelivery(), List.of(email, telegram));

        System.out.println();

        Customer vip = new Customer(
                "Анна VIP",
                "anna@vip.ru",
                "+79998887766",
                null,
                new VipDiscount(),
                true
        );

        List<Product> basket2 = List.of(
                new PhysicalProduct("Кофемашина", 30000, 8.0)
        );

        checkout.checkout(vip, basket2, new CourierDelivery(), List.of(email, sms));
    }
}
