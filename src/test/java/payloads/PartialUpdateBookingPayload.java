package payloads;

import pojo.BookingDates;
import pojo.PartialUpdateBookingRequest;

public class PartialUpdateBookingPayload {

    public static String partialUpdateBooking() {

        return "{\r\n"
                + "    \"bookingdates\": {\r\n"
                + "        \"checkin\": \"2026-10-01\",\r\n"
                + "        \"checkout\": \"2026-10-15\"\r\n"
                + "    }\r\n"
                + "}";
    }
    
    public static PartialUpdateBookingRequest partialUpdateBookingPojo() {

        BookingDates bookingDates = new BookingDates();
        bookingDates.setCheckin("2026-10-01");
        bookingDates.setCheckout("2026-10-15");

        PartialUpdateBookingRequest request = new PartialUpdateBookingRequest();
        request.setBookingdates(bookingDates);

        return request;
    }

}
