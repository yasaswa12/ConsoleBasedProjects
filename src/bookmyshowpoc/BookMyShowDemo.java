package bookmyshowpoc;

public class BookMyShowDemo {

    public static void main(String[] args) {

        BookMyShow bookMyShow = new BookMyShow();

        Customer customer1 = new Customer("Yasaswa", bookMyShow, 4);
        Customer customer2 = new Customer("Sudheer", bookMyShow, 4);
        Customer customer3 = new Customer("Mouni", bookMyShow, 4);

        customer1.start();
        customer2.start();
        customer3.start();
    }
}


// Handles ticket availability and booking
class BookMyShow {

    private int availableTickets = 10;

    /*
     * synchronized prevents multiple threads from booking
     * tickets at the same time and causing a race condition.
     */
    public synchronized void bookTickets(String customerName, int requestedTickets) {

        if (availableTickets >= requestedTickets) {

            availableTickets -= requestedTickets;

            System.out.println(
                "Booking Successful | Customer: " + customerName
                + " | Tickets: " + requestedTickets
                + " | Remaining Tickets: " + availableTickets
            );

        } else {

            System.out.println(
                "Booking Failed | Customer: " + customerName
                + " | Requested: " + requestedTickets
                + " | Available: " + availableTickets
            );
        }
    }
}


// Customer represents a booking request running as a separate thread
class Customer extends Thread {

    private String customerName;
    private BookMyShow bookMyShow;
    private int requestedTickets;

    public Customer(String customerName,
                    BookMyShow bookMyShow,
                    int requestedTickets) {

        this.customerName = customerName;
        this.bookMyShow = bookMyShow;
        this.requestedTickets = requestedTickets;
    }

    @Override
    public void run() {

        bookMyShow.bookTickets(
            customerName,
            requestedTickets
        );
    }
}