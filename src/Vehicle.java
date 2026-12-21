// Common parent class for all vehicles
public abstract class Vehicle {
    protected String brand;
    protected int year;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Each subclass starts and stops in its own way
    public abstract void startEngine();

    public abstract void stopEngine();

    // Same for all vehicles
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Year: " + year);
    }
}