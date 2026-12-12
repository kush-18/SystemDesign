package SystemDesign.ParkingLotSystemDesign.model;

import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;

public class Bike extends Vehicle{
    public Bike(String number) {
        super(number, VehicleType.Bike);
    }
}
