
class BusReservation {
    boolean booked = false;

    // Without synchronization
    void bookSeat(String customer) {
        if (!booked) {
            System.out.println(customer + " is booking the seat...");
            try {
                Thread.sleep(100);
            } catch (Exception e) {
                System.out.println(e);
            }

            booked = true;
            System.out.println(customer + " booked the seat.");
        } else {
            System.out.println(customer + " failed. Seat already booked.");
        }
    }

    // With synchronization
    synchronized void bookSeatSync(String customer) {
        if (!booked) {
            System.out.println(customer + " is booking the seat...");
            booked = true;
            System.out.println(customer + " booked the seat.");
        } else {
            System.out.println(customer + " failed. Seat already booked.");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;
    String name;
    boolean sync;

    Customer(BusReservation bus, String name, boolean sync) {
        this.bus = bus;
        this.name = name;
        this.sync = sync;
    }

    public void run() {
        if (sync)
            bus.bookSeatSync(name);
        else
            bus.bookSeat(name);
    }
}

public class BusReservationDemo {
    public static void main(String[] args) {

        System.out.println("WITHOUT SYNCHRONIZATION");

        BusReservation bus1 = new BusReservation();

        Customer c1 = new Customer(bus1, "Customer 1", false);
        Customer c2 = new Customer(bus1, "Customer 2", false);

        c1.start();
        c2.start();

        try {
            c1.join();
            c2.join();
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("\nWITH SYNCHRONIZATION");

        BusReservation bus2 = new BusReservation();

        Customer c3 = new Customer(bus2, "Customer 1", true);
        Customer c4 = new Customer(bus2, "Customer 2", true);

        c3.start();
        c4.start();
    }
}
