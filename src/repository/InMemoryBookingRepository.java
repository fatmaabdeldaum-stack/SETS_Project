package repository;

import exception.BookingNotFoundException;
import model.Booking;
import java.util.ArrayList;

public class InMemoryBookingRepository implements BookingRepository {
    private final ArrayList<Booking> bookings = new ArrayList<>();

    @Override
    public void save(Booking booking) {
        for (int i = 0; i < bookings.size(); i++) {
            if (bookings.get(i).getBookingId().equals(booking.getBookingId())) {
                bookings.set(i, booking);
                return;
            }
        }
        bookings.add(booking);
    }

    @Override
    public Booking findById(String id) throws BookingNotFoundException {
        for (Booking b : bookings) {
            if (b.getBookingId().equals(id)) {
                return b;
            }
        }
        throw new BookingNotFoundException("Booking not found with ID: " + id);
    }

    @Override
    public ArrayList<Booking> findAll() {
        return new ArrayList<>(bookings);
    }
}
