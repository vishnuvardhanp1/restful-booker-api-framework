package pojo;

public class PartialUpdateBookingRequest {

    private BookingDates bookingDates;

    public PartialUpdateBookingRequest() {
    }

    public PartialUpdateBookingRequest(BookingDates bookingDates) {
        this.bookingDates = bookingDates;
    }

    public BookingDates getBookingdates() {
        return bookingDates;
    }

    public void setBookingdates(BookingDates bookingDates) {
        this.bookingDates = bookingDates;
    }
}