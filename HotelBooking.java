package travelBooking;

public class HotelBooking extends BookingMenu {
	
	private String hotelName;
	private Double rate;
	private int days;

	public HotelBooking(String id, double rate, String hotelName, int days) {
		super(id,rate);
		this.hotelName = hotelName;
		this.rate = rate;
		this.days = days;
		
		confirm();
	}
	
	public boolean checkAvailability() {
        System.out.println("Checking availability for Hotel " + hotelName + " for " + days + " days...");
        // IRL Scenario----> this would check for availability. For now, we'll simulate success.
        return true; 
        
    }
	
	public void generateBill() {
		double tax = this.rate * this.days * 0.10;
        double total = this.rate * this.days + tax;
        
        System.out.println("\n======= HOTEL BILLING =======");
        System.out.println("HOTEL NAME: " + hotelName.toUpperCase());
        System.out.println("RATE:   " + rate);
        System.out.println("STAY:  " + days+"days");
        System.out.println("------------------------------");
        System.out.println("Base Price:  Rs" + this.rate*this.days);
        System.out.println("Service Tax: Rs" + tax);
        System.out.println("GRAND TOTAL: Rs" + total);
        System.out.println("==============================\n");
        
	}

	@Override
	public void confirm() {
		if (checkAvailability()) {
	        System.out.println("Booking " + ref + " confirmed! Ticket sent to email.");
	        generateBill();
	    } else 
	        System.out.println("Booking failed: Room no longer available.");
	    }

	@Override
	public void printInvoice1() {
		// TODO Auto-generated method stub

	}

}
