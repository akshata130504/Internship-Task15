//class TicketCounter {
//
//    int availableTickets = 5;
//
//    void bookTicket(String userName, int ticketsRequested) {
//
//        System.out.println(userName + " is trying to book " + ticketsRequested + " ticket(s)");
//
//        if (availableTickets >= ticketsRequested) {
//
//            try {
//                Thread.sleep(1000); // simulate delay
//            } catch (InterruptedException e) {
//                e.printStackTrace();
//            }
//
//            availableTickets -= ticketsRequested;
//
//            System.out.println(userName + " successfully booked "
//                    + ticketsRequested + " ticket(s)");
//            System.out.println("Remaining tickets: " + availableTickets);
//        } else {
//            System.out.println("Sorry " + userName + ", not enough tickets available.");
//        }
//    }
//}




class TicketCounter {

    int availableTickets = 5;

    synchronized void bookTicket(String userName, int ticketsRequested) {

        System.out.println(userName + " is trying to book " + ticketsRequested + " ticket(s)");

        if (availableTickets >= ticketsRequested) {

            try {
                Thread.sleep(1000); // simulate delay
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            availableTickets -= ticketsRequested;

            System.out.println(userName + " successfully booked "
                    + ticketsRequested + " ticket(s)");
            System.out.println("Remaining tickets: " + availableTickets);
        } else {
            System.out.println("Sorry " + userName + ", not enough tickets available.");
        }
    }
}

