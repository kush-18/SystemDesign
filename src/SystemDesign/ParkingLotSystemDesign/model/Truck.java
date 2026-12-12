package SystemDesign.ParkingLotSystemDesign.model;


import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;

public class Truck extends Vehicle{
    public Truck(String number) {
        super(number, VehicleType.Truck);
    }
}