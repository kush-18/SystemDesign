package SystemDesign.ParkingLotSystemDesign.Strategy.Payment;

import SystemDesign.ParkingLotSystemDesign.enums.PaymentMode;
import SystemDesign.ParkingLotSystemDesign.model.Ticket;

public interface PaymentStrategy {
    boolean processPayment(Ticket ticket, double amount);
}
