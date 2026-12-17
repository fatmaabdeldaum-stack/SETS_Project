package repository;

import exception.BookingNotFoundException;
import model.Booking;
import java.util.ArrayList;

public interface BookingRepository {
    void save(Booking booking);
    Booking findById(String id) throws BookingNotFoundException;
    ArrayList<Booking> findAll();
}