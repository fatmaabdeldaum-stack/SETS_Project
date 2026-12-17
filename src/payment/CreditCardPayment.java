package payment;

public class CreditCardPayment implements Payable, Refundable {
    private final String cardNumber;
    private final boolean approved;

    public CreditCardPayment(String cardNumber, boolean approved) {
        this.cardNumber = cardNumber;
        this.approved = approved;
    }

    @Override
    public boolean pay(double amount) {
        if (!approved) {
            System.out.println("[CARD " + cardNumber + "] Payment declined for $" + amount);
            return false;
        }
        System.out.println("[CARD " + cardNumber + "] Paid $" + amount);
        return true;
    }

    @Override
    public void refund(double amount) {
        System.out.println("[CARD " + cardNumber + "] Refunded $" + amount);
    }
}