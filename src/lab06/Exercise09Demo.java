package lab06;

abstract class Product {
    private final String name;
    private final double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price < 0 ? 0.0 : price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public abstract double calculateFinalPrice();
}

class FoodProduct extends Product {
    // 10% discount on food items.
    private static final double DISCOUNT = 0.10;

    public FoodProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() * (1.0 - DISCOUNT);
    }
}

class ElectronicProduct extends Product {
    // 15% electronics tax added to base price.
    private static final double TAX = 0.15;

    public ElectronicProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() * (1.0 + TAX);
    }
}

class ClothingProduct extends Product {
    // 20% seasonal discount on clothing.
    private static final double SEASONAL_DISCOUNT = 0.20;

    public ClothingProduct(String name, double price) {
        super(name, price);
    }

    @Override
    public double calculateFinalPrice() {
        return getPrice() * (1.0 - SEASONAL_DISCOUNT);
    }
}

public class Exercise09Demo {
    public static void main(String[] args) {
        Product[] products = {
                new FoodProduct("Bread", 1.0),
                new ElectronicProduct("Laptop", 1000.0),
                new ClothingProduct("Jacket", 50.0)
        };

        for (Product product : products) {
            System.out.println(product.getName() + ": " + product.calculateFinalPrice());
        }
    }
}