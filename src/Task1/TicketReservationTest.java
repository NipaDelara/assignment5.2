package Task1;

public class TicketReservationTest {
    public static void main(String[] args) {
        Theater theater = new Theater(10);

        Thread[] customers = new Thread[15];

        customers[0] = new Thread(new Customer(theater, 1, 2));
        customers[1] = new Thread(new Customer(theater, 2, 1));
        customers[2] = new Thread(new Customer(theater, 3, 3));
        customers[3] = new Thread(new Customer(theater, 4, 1));
        customers[4] = new Thread(new Customer(theater, 5, 2));
        customers[5] = new Thread(new Customer(theater, 6, 2));
        customers[6] = new Thread(new Customer(theater, 7, 1));
        customers[7] = new Thread(new Customer(theater, 8, 1));
        customers[8] = new Thread(new Customer(theater, 9, 3));
        customers[9] = new Thread(new Customer(theater, 10, 3));
        customers[10] = new Thread(new Customer(theater, 11, 2));
        customers[11] = new Thread(new Customer(theater, 12, 4));
        customers[12] = new Thread(new Customer(theater, 13, 1));
        customers[13] = new Thread(new Customer(theater, 14, 4));
        customers[14] = new Thread(new Customer(theater, 15, 3));

        for (Thread customer : customers) {
            customer.start();
        }

        for (Thread customer : customers) {
            try {
                customer.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("Remaining seats: " + theater.getAvailableSeats());
    }
}
