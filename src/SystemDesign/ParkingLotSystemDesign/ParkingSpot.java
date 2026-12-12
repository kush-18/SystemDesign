package SystemDesign.ParkingLotSystemDesign;

import SystemDesign.ParkingLotSystemDesign.enums.SpotType;
import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;
import SystemDesign.ParkingLotSystemDesign.model.Vehicle;

public class ParkingSpot {

    private final int id;
    private final int floorNumber;
    private final SpotType spotType;
    private Vehicle parkedVehicle;

    public ParkingSpot(int id, int floorNumber, SpotType spotType) {
        this.parkedVehicle = null;
        this.id = id;
        this.floorNumber = floorNumber;
        this.spotType = spotType;
    }

    public int getId() {
        return id;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }
    public boolean isAvailable() {
        return this.parkedVehicle == null;
    }
    public boolean canFit(Vehicle vehicle) {
        VehicleType type = vehicle.getVehicleType();
        SpotType spot = this.spotType;
        if(spot == SpotType.Compact) {
            if(type == VehicleType.Truck) return false;
        }
        if(spot == SpotType.Regular) {
            if(type == VehicleType.Truck) return false;
        }
        return true;
    }
    public boolean parkVehicle(Vehicle vehicle) {
        if(!isAvailable()) return false;
        if(!canFit(vehicle)) return false;
        this.parkedVehicle = vehicle;
        return true;
    }
    public Vehicle removeVehicle( ) {
        Vehicle vehicle = this.parkedVehicle;
        this.parkedVehicle = null;
        return vehicle;
    }
}
