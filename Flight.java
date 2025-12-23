package travelBooking;

public class Flight extends BookingMenu{

	private String flightNumber;
    private String seatClass;
    private String destination;
    
	public Flight(String ref, double price, String flightNum, String seatClass, String destination ) {
		super(ref, price);
		this.destination = destination;
		this.flightNumber = flightNum;
		this.seatClass = seatClass;
		
		confirm();
				
	}
		
	public boolean checkAvailability() {
        System.out.println("Checking availability for Flight " + flightNumber + " to " + destination + "...");
        // IRL Scenario----> this would check for availability. For now, we'll simulate success.
        return true; 
        
    }
	
	public void generateBill() {
		
        double tax = this.price * 0.10;
        double total = this.price + tax;

        System.out.println("\n======= FLIGHT BILLING =======");
        System.out.println("Destination: " + destination.toUpperCase());
        System.out.println("Flight No:   " + flightNumber);
        System.out.println("Seat Class:  " + seatClass);
        System.out.println("------------------------------");
        System.out.println("Base Price:  Rs" + price);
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
        System.out.println("Booking failed: Flight no longer available.");
    }

	@Override
	public void printInvoice1() {
		System.out.println("Flight Receipt: $" + price);
	}

}
