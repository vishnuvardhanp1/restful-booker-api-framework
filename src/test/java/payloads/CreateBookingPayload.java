package payloads;

import pojo.Booking;
import pojo.BookingDates;

public class CreateBookingPayload {

    public static String createValidBooking() {

        return "{\r\n"
                + "    \"firstname\": \"Vishnu\",\r\n"
                + "    \"lastname\": \"Vardhan\",\r\n"
                + "    \"totalprice\": 1500,\r\n"
                + "    \"depositpaid\": true,\r\n"
                + "    \"bookingdates\": {\r\n"
                + "        \"checkin\": \"2026-08-01\",\r\n"
                + "        \"checkout\": \"2026-08-05\"\r\n"
                + "    },\r\n"
                + "    \"additionalneeds\": \"Breakfast\"\r\n"
                + "}";
    }
    
    public static Booking createValidPojo() {

        BookingDates bookingDates = new BookingDates();
        bookingDates.setCheckin("2026-07-20");
        bookingDates.setCheckout("2026-07-25");

        Booking booking = new Booking();
        booking.setFirstname("John");
        booking.setLastname("Smith");
        booking.setTotalprice(111);
        booking.setDepositpaid(true);
        booking.setBookingdates(bookingDates);
        booking.setAdditionalneeds("Breakfast");

        return booking;
    }

   

}