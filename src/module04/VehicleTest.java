package module04;

public class VehicleTest {
    public static void main(String[] args) {

        Car car = new Car("Toyota", "Camry", 2022, 4, "Automatic");
        Motorcycle bike = new Motorcycle("Yamaha", "R6", 2020, "Sport", false);

        Garage garage = new Garage();
        garage.addVehicle(car);
        garage.addVehicle(bike);

        Fleet fleet = new Fleet();
        fleet.addGarage(garage);

        fleet.showAllVehicles();
    }
}
