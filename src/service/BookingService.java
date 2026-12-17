package service;

import discount.DiscountStrategy;
import exception.BookingNotFoundException;
import exception.PaymentFailedException;
import model.Booking;
import model.Customer;
import model.Event;
import notification.NotificationChannel;
import payment.Payable;
import payment.RefundPolicy;
import payment.Refundable;
import repository.BookingRepository;

public class BookingService {
    private final BookingRepository repository;
    private final RefundPolicy refundPolicy;
    private final NotificationChannel notificationChannel;
    private int counter = 1;

    public BookingService(BookingRepository repository, RefundPolicy refundPolicy, NotificationChannel notificationChannel) {
        this.repository = repository;
        this.refundPolicy = refundPolicy;
        this.notificationChannel = notificationChannel;
    }

    public Booking createBooking(Customer customer) {
        String id = "B" + counter++;
        Booking booking = new Booking(id, customer);
        repository.save(booking);
        return booking;
    }

    public void addItem(String bookingId, Event event, int quantity) throws BookingNotFoundException {
        Booking booking = repository.findById(bookingId);
        booking.addItem(event, quantity);
        repository.save(booking);
    }

    public void applyDiscount(String bookingId, DiscountStrategy discount) throws BookingNotFoundException {
        Booking booking = repository.findById(bookingId);
        booking.setDiscount(discount);
        repository.save(booking);
    }

    public double checkout(String bookingId, Payable paymentMethod) throws BookingNotFoundException, PaymentFailedException {
        Booking booking = repository.findById(bookingId);
        double finalTotal = booking.calculateFinalTotal();

        boolean success = paymentMethod.pay(finalTotal);
        if (!success) {
            throw new PaymentFailedException("Payment declined for booking " + bookingId);
        }

        booking.markPaid(finalTotal);
        repository.save(booking);
        notificationChannel.send(
            booking.getCustomer().getEmail(),
            "Booking " + bookingId + " confirmed! Total paid: " + finalTotal
        );
        return finalTotal;
    }

    public void cancel(String bookingId, Refundable refundMethod) throws BookingNotFoundException {
        Booking booking = repository.findById(bookingId);

        booking.markCancelled();

        double refundAmount = refundPolicy.calculateRefund(booking.getAmountPaid());
        refundMethod.refund(refundAmount);

        repository.save(booking);
        notificationChannel.send(
            booking.getCustomer().getEmail(),
            "Booking " + bookingId + " cancelled. Refunded amount: " + refundAmount
        );
    }
}
