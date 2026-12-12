package SystemDesign.ParkingLotSystemDesign.model;

import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;

public class Vehicle {
    private final String registrationNumber;
    public final VehicleType type;

    public Vehicle(String registrationNumber, VehicleType type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
    }

    public String getRegistrationNumber() {
        return registrationNumber;
    }

    public VehicleType getVehicleType() {
        return type;
    }
}
