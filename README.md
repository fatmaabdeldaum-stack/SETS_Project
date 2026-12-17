# Smart Event Ticketing & Reservation System (SETS)

A Java-based event ticketing and reservation system structured around modular packages, interfaces, and object-oriented design principles.

## Project Structure

- `model`: Core domain entities (`Customer`, `Event`, `BookingItem`, `Booking`).
- `discount`: Discount strategies (`DiscountStrategy`, `NoDiscount`, `PercentageDiscount`, `VipDiscount`).
- `payment`: Payment, refund execution, and refund policy (`Payable`, `Refundable`, `RefundPolicy`, `FullRefundPolicy`, `CreditCardPayment`, `CashPayment`).
- `notification`: Notification delivery abstractions and channels (`NotificationChannel`, `EmailNotification`, `SmsNotification`).
- `repository`: Booking storage and retrieval (`BookingRepository`, `InMemoryBookingRepository`).
- `exception`: Domain-specific exceptions (`BookingNotFoundException`, `PaymentFailedException`).
- `service`: Core workflow orchestration (`BookingService`).
- `Main.java`: Entry point and test scenarios.

## How to Compile and Run

From the project root directory:

```bash
javac -d out $(find src -name "*.java")
java -cp out Main
