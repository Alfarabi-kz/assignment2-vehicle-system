// Entry point: creates vehicles and drivers and shows how they work
public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2020, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2022, false);
        Truck truck = new Truck("Volvo", 2018, 12.5, 3);

        Driver driver1 = new Driver("Aidar", "KZ12345");
        Driver driver2 = new Driver("Dana", "KZ67890");

        // One driver can have several vehicles
        car.setDriver(driver1);
        truck.setDriver(driver1);
        motorcycle.setDriver(driver2);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (Vehicle vehicle : vehicles) {
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
            vehicle.displayDriver();
            System.out.println();
        }
    }
}