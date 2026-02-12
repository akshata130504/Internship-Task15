class BookingThread extends Thread {

    TicketCounter counter;
    String userName;
    int tickets;

    BookingThread(TicketCounter counter, String userName, int tickets) {
        this.counter = counter;
        this.userName = userName;
        this.tickets = tickets;
    }

    public void run() {
        counter.bookTicket(userName, tickets);
    }
}
