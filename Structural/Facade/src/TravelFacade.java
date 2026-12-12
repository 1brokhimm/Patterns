
public class TravelFacade {

    private FlightBooking flightBooking;
    private HotelBooking hotelBooking;
    private Payment payment;

    public TravelFacade() {
        flightBooking = new FlightBooking();
        hotelBooking = new HotelBooking();
        payment = new Payment();
    }

    public void bookTravel() {
        System.out.println("===== SAYOHATNI BRON QILISH =====");

        flightBooking.bookFlight();
        hotelBooking.bookHotel();
        payment.makePayment();

        System.out.println("Sayohat muvaffaqiyatli bron qilindi!");
    }

    public void cancelTravel() {
        System.out.println("\n===== SAYOHATNI BEKOR QILISH =====");

        flightBooking.cancelFlight();
        hotelBooking.cancelHotel();
        payment.refundPayment();

        System.out.println("Sayohat bekor qilindi!");
    }
}
