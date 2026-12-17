package discount;

public class VipDiscount implements DiscountStrategy {
    private final double discountRate;

    public VipDiscount(double discountRate) {
        this.discountRate = discountRate;
    }

    @Override
    public double applyDiscount(double amount) {
        return amount - (amount * discountRate);
    }
}