package SystemDesign.ParkingLotSystemDesign.model;

import SystemDesign.ParkingLotSystemDesign.enums.PaymentStatus;
import SystemDesign.ParkingLotSystemDesign.enums.PricingStrategyType;
import SystemDesign.ParkingLotSystemDesign.enums.VehicleType;

import java.nio.file.Path;
import java.time.LocalDateTime;
public class Ticket {
    private String ticketId;
    private LocalDateTime entryTime;
    private Vehicle vehicle;
    private String floorId;
    private String spotId;

    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    public Ticket(String ticketId, LocalDateTime entryTime, Vehicle vehicle, String floorId, String spotId, PaymentStatus paymentStatus) {
        this.ticketId = ticketId;
        this.entryTime = entryTime;
        this.vehicle = vehicle;
        this.floorId = floorId;
        this.spotId = spotId;
        this.paymentStatus = paymentStatus;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public void setFloorId(String floorId) {
        this.floorId = floorId;
    }

    public void setSpotId(String spotId) {
        this.spotId = spotId;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public String getFloorId() {
        return floorId;
    }

    public String getSpotId() {
        return spotId;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }
}
