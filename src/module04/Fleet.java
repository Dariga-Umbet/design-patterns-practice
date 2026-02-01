package module04;

import java.util.ArrayList;
import java.util.List;

public class Fleet {
    private List<Garage> garages = new ArrayList<>();

    public void addGarage(Garage garage) {
        garages.add(garage);
    }

    public void removeGarage(Garage garage) {
        garages.remove(garage);
    }

    public void showAllVehicles() {
        for (Garage garage : garages) {
            for (Vehicle vehicle : garage.getVehicles()) {
                System.out.println(vehicle.getInfo());
            }
        }
    }
}
