package travelBooking;
import java.util.*;
public class BookingManager {
	
	private List<BookingMenu> itinerary = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
		new BookingManager().start();
	}
    
    public void start() {
    	System.out.println("Welcome to your Travel Booking System");
    	boolean status = true;
    	
    	while(status) {
    		System.out.println("\n--- Main Menu ---\n");
            System.out.println("1. Book a Flight\n2. Book a Hotel\n3. View Itinerary");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");
            
            int ch = sc.nextInt();
            
            switch(ch) {
            case 1:
            	bookFlights();
            	break;
            	
            case 2:
            	bookHotel();
            	break;
            	
            case 3:
            	showItinerary();
            	break;
            	
            case 4:
            	status = false;
            	break;
            	
            	default:
            		break;
            }
    	}
    	System.out.println("Thankyou for using our services");
    	
    }
    
    private void bookFlights() {
    	sc.nextLine();
    	System.out.println("Enter destination :");
    	String destination = sc.nextLine();
    	System.out.print("Enter Flight Number: ");
        String flightNum = sc.nextLine();
        System.out.print("Enter Base Price: ");
        double price = sc.nextDouble();
        sc.nextLine(); 
        System.out.print("Enter Class (Economy/Business): ");
        String seatClass = sc.nextLine();

        itinerary.add(new Flight("FL-" + flightNum, price, flightNum, seatClass, destination));
        System.out.println("Flight added to your package.");
    }
    
    private void showItinerary() {
        if (itinerary.isEmpty()) {
            System.out.println("Your itinerary is empty.");
            return;
        }

        double total = 0;
        System.out.println("\n--- YOUR CURRENT BOOKINGS ---");
        for (BookingMenu booking : itinerary) {
            booking.displayDetails(); 
            booking.confirm();       
            System.out.println("----------------------------");
        }
        
        // Calculate total (Example of simple logic)
        for(BookingMenu b : itinerary) {
            // Note: In a real app, use a getter here for the complete bill
            //  Do it later
        	b.displayDetails();
        	b.confirm();
        	System.out.println(b.getPrice());
        	total += b.getPrice();
        	
        }
        
        System.out.println("TOTAL PAYABLE PRICE: Rs"+total);
        System.out.println("========================");
    }
    
    private void bookHotel() {
    	sc.nextLine();
        System.out.print("Enter Hotel Name: ");
        String hotelName = sc.nextLine();
        System.out.print("Enter Price per Day: ");
        double rate = sc.nextDouble();
        System.out.print("Enter Number of Days: ");
        int days = sc.nextInt();

        itinerary.add(new HotelBooking("HTL-" + hotelName.hashCode(), rate, hotelName, days));
        System.out.println("Hotel added to your package.");
    }
}
