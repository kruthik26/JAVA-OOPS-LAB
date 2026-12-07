class BusReservation {
    int availableseats = 1;

  synchronized void bookseat(String customer) {
        if (availableseats > 0) {
            System.out.println(customer + " is trying to book seat");

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

            availableseats--;

            System.out.println(customer + " successfully booked seat");
        }
        else {
            System.out.println(customer +
                " failed to book seat. Seat not available");
        }
    }
}

class Customer extends Thread {
    BusReservation bus;

    Customer(BusReservation bus, String name) {
        super(name);
        this.bus = bus;
    }

    public void run() {
        bus.bookseat(Thread.currentThread().getName());
    }
}

public class lab9_Multithreading {
    public static void main(String[] args) {
        BusReservation bus = new BusReservation();
        
        System.out.println("NAME: Kruthik D");
        System.out.println("USN:1WN25CS115");


        Customer c1 = new Customer(bus, "Customer 1");
        Customer c2 = new Customer(bus, "Customer 2");

        c1.start();
        c2.start();
    }
}