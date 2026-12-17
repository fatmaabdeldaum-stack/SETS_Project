package payment;

public class CashPayment implements Payable {
    @Override
    public boolean pay(double amount) {
        System.out.println("[CASH] Received $" + amount);
        return true;
    }
}
