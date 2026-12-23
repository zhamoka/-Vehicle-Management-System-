public class Main {

    public static void main(String[] args) {

        Driver driver1 = new Driver("Ali", "A12345");
        Driver driver2 = new Driver("Aruzhan", "B67890");

        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("BMW", 2023, false);
        Truck truck = new Truck("Mercedec", 2025, 10.5, 6);

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck};

        for (int i = 0; i < vehicles.length; i++) {

            System.out.println("\n----------------");

            vehicles[i].startEngine();

            vehicles[i].displayInfo();

            vehicles[i].stopEngine();

            System.out.println("Driver information:");

            if (vehicles[i].getDriver() != null) {
                vehicles[i].getDriver().displayDriverInfo();
            }
        }
    }
}