package SystemDesign.ParkingLotSystemDesign.Factory;

import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;
import SystemDesign.ParkingLotSystemDesign.model.Bike;
import SystemDesign.ParkingLotSystemDesign.model.Car;
import SystemDesign.ParkingLotSystemDesign.model.Truck;
import SystemDesign.ParkingLotSystemDesign.model.Vehicle;

public class VehicleFactory {
    public static Vehicle create(String number, VehicleType type) {
        return switch (type) {
            case Car -> new Car(number);
            case Bike -> new Bike(number);
            case Truck -> new Truck(number);
        };
    }
}
