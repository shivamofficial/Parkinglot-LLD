package strategy.payment;

import entity.Ticket;

public interface PaymentStrategy {
    boolean processPayment(Ticket ticket, double amount);
}
