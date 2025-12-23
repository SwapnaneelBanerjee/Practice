package travelBooking;

import java.util.*;

public class TravelPackage {
	private List<BookingMenu> items = new ArrayList<>();

    public void addBooking(BookingMenu item) {
        items.add(item);
    }

    public void processAll() {
        for (BookingMenu item : items) {
            item.confirm();      
            item.printInvoice1(); 
        }
    }
}
