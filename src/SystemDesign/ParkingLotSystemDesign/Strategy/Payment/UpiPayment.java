package SystemDesign.ParkingLotSystemDesign.Strategy.Payment;

import SystemDesign.ParkingLotSystemDesign.model.Ticket;

public class UpiPayment implements PaymentStrategy{
    @Override
    public boolean processPayment(Ticket ticket, double amount) {
        System.out.println("Paid amount " + amount + "for ticket" + ticket.getTicketId() + "via UPI");
        return  true;
    }
}
