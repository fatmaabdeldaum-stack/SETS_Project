package model;

import discount.DiscountStrategy;
import discount.NoDiscount;
import java.util.ArrayList;

public class Booking {
    private final String bookingId;
    private final Customer customer;
    private final ArrayList<BookingItem> items = new ArrayList<>();
    private DiscountStrategy discount = new NoDiscount();
    private boolean paid = false;
    private boolean cancelled = false;
    private double amountPaid = 0.0;

    public Booking(String bookingId, Customer customer) {
        this.bookingId = bookingId;
        this.customer = customer;
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void addItem(Event event, int quantity) {
        items.add(new BookingItem(event, quantity));
    }

    public void setDiscount(DiscountStrategy discount) {
        if (discount != null) {
            this.discount = discount;
        }
    }

    public double calculateSubtotal() {
        double sum = 0.0;
        for (BookingItem item : items) {
            sum += item.getSubtotal();
        }
        return sum;
    }

    public double calculateFinalTotal() {
        return discount.applyDiscount(calculateSubtotal());
    }

    public void markPaid(double amount) {
        this.paid = true;
        this.amountPaid = amount;
    }

    public void markCancelled() {
        this.cancelled = true;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public boolean isPaid() {
        return paid;
    }

    public boolean isCancelled() {
        return cancelled;
    }
}