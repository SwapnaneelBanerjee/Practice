package travelBooking;

// Using 'abstract' because we don't want anyone to create a generic "BookingMenu" object
public abstract class BookingMenu implements Bookable {
    protected String ref;
    protected double price;

    public BookingMenu(String ref, double price) {
        this.ref = ref;
        this.price = price;
    }
    

    public void displayDetails() {
        System.out.println("Booking Reference: " + ref);
        System.out.println("Base Price: Rs" + price);
    }

    public double getPrice() {
        return this.price;
    }

    // Abstract method: Every child (Flight/Hotel) MUST write their own version
    public abstract void printInvoice1();
}