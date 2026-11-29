package practice.solid.level2.model;

import practice.solid.level2.discount.DiscountPolicy;

public class Customer {

    private final String name;
    private final String email;
    private final String phone;
    private final String telegramId;
    private final DiscountPolicy discountPolicy;
    private final boolean freeCourierDelivery;

    public Customer(String name, String email, String phone, String telegramId, DiscountPolicy discountPolicy, boolean freeCourierDelivery) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.telegramId = telegramId;
        this.discountPolicy = discountPolicy;
        this.freeCourierDelivery = freeCourierDelivery;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getTelegramId() { return telegramId; }
    public DiscountPolicy getDiscountPolicy() { return discountPolicy; }
    public boolean hasFreeCourierDelivery() { return freeCourierDelivery; }
}
