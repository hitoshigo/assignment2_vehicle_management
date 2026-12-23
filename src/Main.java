public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Arman", "KZ1234567");
        Driver driver2 = new Driver("Azhar", "KZ7654321");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Yamaha", 2021, false);
        Truck truck = new Truck("Volvo", 2020, 18.5, 6);

        car.assignDriver(driver1);
        motorcycle.assignDriver(driver2);
        truck.assignDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (int i = 0; i < vehicles.length; i++) {
            System.out.println("\n VEHICLE " + (i + 1) + " :");
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();

            System.out.println(" Driver Information:");
            Driver driver = vehicles[i].getDriver();
            if (driver != null) {
                driver.displayDriverInfo();
            } else {
                System.out.println("No driver assigned.");
            }
        }
    }
}
