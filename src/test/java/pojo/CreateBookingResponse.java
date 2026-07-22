package pojo;

public class CreateBookingResponse {
	private int bookingid;
	private Booking booking;
	/**
	 * @return the bookingid
	 */
	public int getBookingid() {
		return bookingid;
	}
	/**
	 * @param bookingid the bookingid to set
	 */
	public void setBookingid(int bookingid) {
		this.bookingid = bookingid;
	}
	/**
	 * @return the booking
	 */
	public Booking getBooking() {
		return booking;
	}
	/**
	 * @param booking the booking to set
	 */
	public void setBooking(Booking booking) {
		this.booking = booking;
	}
	
}
