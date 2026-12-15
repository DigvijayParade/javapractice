package constructor;

public class Smartphone extends Device {
    String model;
    double price;

    public Smartphone() {
        this("Base Model", 15000.0);
    }

    public Smartphone(String model, double price) {
        super();
        this.model = model;
        this.price = price;
    }

    public Smartphone(String brand, int warrantyYears, String model, double price) {
        super(brand, warrantyYears);
        this.model = model;
        this.price = price;
    }

    public Smartphone(Smartphone other) {
        super(other);
        this.model = other.model;
        this.price = other.price;
    }

    public void showFullDetails() {
        showDeviceInfo();
        System.out.println("Model: " + this.model);
        System.out.println("Price: " + this.price);
    }
}