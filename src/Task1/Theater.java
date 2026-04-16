package Task1;
class Theater {
    private int availableSeats;

    public Theater(int availableSeats) {
        this.availableSeats = availableSeats;
    }

    public synchronized boolean reserveTickets(int customerId, int tickets) {
        if (tickets <= availableSeats) {
            availableSeats -= tickets;
            System.out.println("Customer " + customerId + " reserved " + tickets + " tickets.");
            return true;
        } else {
            System.out.println("Customer " + customerId + " couldn't reserve " + tickets + " tickets.");
            return false;
        }
    }

    public int getAvailableSeats() {
        return availableSeats;
    }
}

class Customer implements Runnable {
    private final Theater theater;
    private final int customerId;
    private final int ticketsToReserve;

    public Customer(Theater theater, int customerId, int ticketsToReserve) {
        this.theater = theater;
        this.customerId = customerId;
        this.ticketsToReserve = ticketsToReserve;
    }

    @Override
    public void run() {
        theater.reserveTickets(customerId, ticketsToReserve);
    }
}

