package Utilities;

import java.io.Serializable;

public class Bookingdates implements Serializable{
	private String checkin;
	private String checkout;
	
	public Bookingdates() {}
	
	public Bookingdates(String checkin, String checkout) {
		super();
		/*
		 * this.checkin = checkin; this.checkout = checkout;
		 */
		
		setCheckin(checkin);
		setCheckout(checkout);
	}
	public String getCheckin() {
		return checkin;
	}
	public void setCheckin(String checkin) {
		this.checkin = checkin;
	}
	public String getCheckout() {
		return checkout;
	}
	public void setCheckout(String checkout) {
		this.checkout = checkout;
	}
	
}
