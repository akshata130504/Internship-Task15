public class TicketBookingApp {

    public static void main(String[] args) {

        TicketCounter counter = new TicketCounter();

        BookingThread t1 = new BookingThread(counter, "Akshu", 3);
        BookingThread t2 = new BookingThread(counter, "Riya", 2);
        BookingThread t3 = new BookingThread(counter, "Anu", 2);

        t1.start();
        t2.start();
        t3.start();
    }
}
