// Common parent class for all vehicles
public abstract class Vehicle {
    protected String brand;
    protected int year;
    private Driver driver;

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
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Check for null: a vehicle may have no driver yet
    public void displayDriver() {
        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned");
        }
    }
}