package practice.solid.level2.model;

public class PhysicalProduct extends Product implements Weighable {
    private final double weight;

    public PhysicalProduct(String name, int price, double weight) {
        super(name, price);
        this.weight = weight;
    }

    @Override
    public double getWeight() {
        return weight;
    }
}
