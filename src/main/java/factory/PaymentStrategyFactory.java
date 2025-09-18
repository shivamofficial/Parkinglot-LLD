package factory;

import enumpack.PaymentMode;
import strategy.payment.CardPayment;
import strategy.payment.CashPayment;
import strategy.payment.PaymentStrategy;
import strategy.payment.UpiPayment;

import static enumpack.PaymentMode.*;

public class PaymentStrategyFactory {
    public static PaymentStrategy get(PaymentMode mode) {
        return switch (mode) {
            case CASH -> new CashPayment();
            case UPI -> new UpiPayment();
            case CARD -> new CardPayment();
        };
    }
}