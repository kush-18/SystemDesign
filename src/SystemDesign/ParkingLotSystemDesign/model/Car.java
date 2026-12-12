package SystemDesign.ParkingLotSystemDesign.model;

import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;

public class Car extends Vehicle{
    public Car(String number) {
        super(number, VehicleType.Car);
    }
}