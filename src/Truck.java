public class Truck extends Vehicle {

    private double capacity;
    private int numAxles;

    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    public void startEngine() {
        System.out.println("Truck engine started");
    }

    public void stopEngine() {
        System.out.println("Truck engine stopped");
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Capacity: " + capacity);
        System.out.println("Number of axles: " + numAxles);
    }
}