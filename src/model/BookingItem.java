package model;

public class BookingItem {
    private final Event event;
    private final int quantity;

    public BookingItem(Event event, int quantity) {
        this.event = event;
        this.quantity = quantity;
    }

    public Event getEvent() {
        return event;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getSubtotal() {
        return event.getBasePrice() * quantity;
    }
}
