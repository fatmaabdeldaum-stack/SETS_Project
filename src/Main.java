import discount.PercentageDiscount;
import exception.BookingNotFoundException;
import exception.PaymentFailedException;
import model.Booking;
import model.Customer;
import model.Event;
import notification.EmailNotification;
import notification.NotificationChannel;
import payment.CashPayment;
import payment.CreditCardPayment;
import payment.FullRefundPolicy;
import payment.RefundPolicy;
import repository.BookingRepository;
import repository.InMemoryBookingRepository;
import service.BookingService;

public class Main {
    public static void main(String[] args) {
        BookingRepository repo = new InMemoryBookingRepository();
        RefundPolicy refundPolicy = new FullRefundPolicy();
        NotificationChannel notifier = new EmailNotification();
        BookingService service = new BookingService(repo, refundPolicy, notifier);

        Customer c1 = new Customer("C1", "Fatma", "fatma@example.com");
        Event concert = new Event("E1", "Cairo Concert", 200.0);
        Event match = new Event("E2", "Football Match", 100.0);

        
        try {
            Booking b1 = service.createBooking(c1);
            service.addItem(b1.getBookingId(), concert, 2);
            service.addItem(b1.getBookingId(), match, 1);
            service.applyDiscount(b1.getBookingId(), new PercentageDiscount(10));
            double paid = service.checkout(b1.getBookingId(), new CreditCardPayment("1234", true));
            System.out.println("Test 1 Paid: " + paid);
        } catch (Exception e) {
            System.out.println("Test 1 Error: " + e.getMessage());
        }

        
        try {
            Booking b2 = service.createBooking(c1);
            service.addItem(b2.getBookingId(), concert, 1);
            service.checkout(b2.getBookingId(), new CreditCardPayment("9999", false));
        } catch (PaymentFailedException | BookingNotFoundException e) {
            System.out.println("Test 2 Expected Exception: " + e.getMessage());
        }

        
        try {
            Booking b3 = service.createBooking(c1);
            service.addItem(b3.getBookingId(), match, 2);
            service.checkout(b3.getBookingId(), new CashPayment());
            CreditCardPayment cardForRefund = new CreditCardPayment("1234", true);
            service.cancel(b3.getBookingId(), cardForRefund);
            System.out.println("Test 3 Cancelled: " + b3.isCancelled());
        } catch (Exception e) {
            System.out.println("Test 3 Error: " + e.getMessage());
        }
    }
}