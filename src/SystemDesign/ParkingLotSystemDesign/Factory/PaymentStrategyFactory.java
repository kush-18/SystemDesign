package SystemDesign.ParkingLotSystemDesign.Factory;

import SystemDesign.ParkingLotSystemDesign.Strategy.Payment.CardPayment;
import SystemDesign.ParkingLotSystemDesign.Strategy.Payment.CashPayment;
import SystemDesign.ParkingLotSystemDesign.Strategy.Payment.PaymentStrategy;
import SystemDesign.ParkingLotSystemDesign.Strategy.Payment.UpiPayment;
import SystemDesign.ParkingLotSystemDesign.enums.PaymentMode;

public class PaymentStrategyFactory {
    public static PaymentStrategy create(PaymentMode mode) {
        return switch (mode) {
            case UPI -> new UpiPayment();
            case CARD -> new CardPayment();
            case CASH -> new CashPayment();
        };
    }
}
