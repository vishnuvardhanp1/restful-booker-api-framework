package payloads;

import pojo.Booking;
import pojo.BookingDates;


public class UpdateBookingPayload {

    public static String updateBooking() {

        return "{\r\n"
                + "    \"firstname\": \"Vishnu\",\r\n"
                + "    \"lastname\": \"Vardhan\",\r\n"
                + "    \"totalprice\": 2500,\r\n"
                + "    \"depositpaid\": false,\r\n"
                + "    \"bookingdates\": {\r\n"
                + "        \"checkin\": \"2026-09-01\",\r\n"
                + "        \"checkout\": \"2026-09-10\"\r\n"
                + "    },\r\n"
                + "    \"additionalneeds\": \"Lunch\"\r\n"
                + "}";
    }
    public static Booking UpdateBookingPojo() {

        BookingDates bookingDates = new BookingDates();
        bookingDates.setCheckin("2026-08-20");
        bookingDates.setCheckout("2026-08-25");

        Booking booking = new Booking();
        booking.setFirstname("John");
        booking.setLastname("Smith");
        booking.setTotalprice(1110);
        booking.setDepositpaid(true);
        booking.setBookingdates(bookingDates);
        booking.setAdditionalneeds("Breakfast");

        return booking;
    }
}
