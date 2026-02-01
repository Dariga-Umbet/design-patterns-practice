package module04;

public class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void startEngine() {
        System.out.println(brand + " " + model + " engine started");
    }

    public void stopEngine() {
        System.out.println(brand + " " + model + " engine stopped");
    }

    public String getInfo() {
        return brand + " " + model + " (" + year + ")";
    }
}
