package Utilities;

public class Booking {


	private String firstname;
	private String lastname;
	private int totalprice;
	private boolean depositpaid;
	private String additionalneeds;
	private Bookingdates bookingdates;
	
	public Booking() {}
	
	public Booking(String firstname, String lastname, int totalprice, boolean depositpaid, String additionalneeds,Bookingdates bookingdates) {
		super();
		/*
		 * this.firstname = firstname; this.lastname = lastname; this.totalprice =
		 * totalprice; this.depositpaid = depositpaid; this.bookingdates = bookingdates;
		 */
		
		setfirstname(firstname);
		setlastname(lastname);
		settotalprice(totalprice);
		setDepositpaid(depositpaid);
		setAdditionalneeds(additionalneeds);
		setBookingdates(bookingdates);
	}
	public String getfirstname() {
		return firstname;
	}
	public void setfirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getlastname() {
		return lastname;
	}
	public void setlastname(String lastname) {
		this.lastname = lastname;
	}
	public int gettotalprice() {
		return totalprice;
	}
	public void settotalprice(int totalprice) {
		this.totalprice = totalprice;
	}
	public boolean isDepositpaid() {
		return depositpaid;
	}
	public void setDepositpaid(boolean depositpaid) {
		this.depositpaid = depositpaid;
	}
	
	public Bookingdates getBookingdates() {
		return bookingdates;
	}
	public void setBookingdates(Bookingdates bookingdates) {
		this.bookingdates = bookingdates;
	}
	public String getAdditionalneeds() {
		return additionalneeds;
	}
	public void setAdditionalneeds(String additionalneeds) {
		this.additionalneeds = additionalneeds;
	}
	
	
	

}
