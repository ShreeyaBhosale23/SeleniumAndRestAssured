package Utilities;

public class BookingResponse {
	private int bookingid;
	
	
	private Booking booking;
	
	public BookingResponse() {}
	public BookingResponse(int bookingid, Booking booking) {
		super();
		/*
		 * this.bookingid = bookingid; this.additionalneeds = additionalneeds;
		 * this.booking = booking;
		 */
		
		setBookingid(bookingid);
		setBooking(booking);
	}
	public int getBookingid() {
		return bookingid;
	}
	public void setBookingid(int bookingid) {
		this.bookingid = bookingid;
	}
	
	public Booking getBooking() {
		return booking;
	}
	public void setBooking(Booking booking) {
		this.booking = booking;
	}
}
