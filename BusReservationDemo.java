class BusReservation {
private int availableSeats = 1;
public void bookSeatUnsynchronized(String customerName, int seatsRequested) {
System.out.println(customerName + " is trying to book " + seatsRequested + " seat(s) [Unsynchronized]...");
if (availableSeats >= seatsRequested) {
System.out.println("Seats available for " + customerName + ". Processing booking...");
try {
Thread.sleep(500);
} catch (InterruptedException e) {
System.out.println(e.getMessage());
}
availableSeats -= seatsRequested;
System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining: " + availableSeats);
} else {
System.out.println("FAILED: Sorry " + customerName + ", not enough seats available.");
}
}
public synchronized void bookSeatSynchronized(String customerName, int seatsRequested) {
System.out.println(customerName + " is trying to book " + seatsRequested + " seat(s) [Synchronized]...");
if (availableSeats >= seatsRequested) {
System.out.println("Seats available for " + customerName + ". Processing booking...");
try {
Thread.sleep(500);
} catch (InterruptedException e) {
System.out.println(e.getMessage());
}
availableSeats -= seatsRequested;
System.out.println("SUCCESS: " + customerName + " booked " + seatsRequested + " seat(s). Remaining: " + availableSeats);
} else {
System.out.println("FAILED: Sorry " + customerName + ", not enough seats available.");
}
}
public void resetSeats() {
this.availableSeats = 1;
}
}
class CustomerThread extends Thread {
private BusReservation bus;
private String customerName;
private int seatsRequested;
private boolean useSync;
public CustomerThread(BusReservation bus, String customerName, int seatsRequested, boolean useSync) {
this.bus = bus;
this.customerName = customerName;
this.seatsRequested = seatsRequested;
this.useSync = useSync;
}
@Override
public void run() {
if (useSync) {
bus.bookSeatSynchronized(customerName, seatsRequested);
} else {
bus.bookSeatUnsynchronized(customerName, seatsRequested);
}
}
}
public class BusReservationDemo {
public static void main(String[] args) throws InterruptedException {
BusReservation bus = new BusReservation();
System.out.println("=== SCENARIO 1: WITHOUT SYNCHRONIZATION (RACE CONDITION) ===");
CustomerThread c1 = new CustomerThread(bus, "Alice", 1, false);
CustomerThread c2 = new CustomerThread(bus, "Bob", 1, false);
c1.start();
c2.start();
c1.join();
c2.join();
System.out.println("\n=== SCENARIO 2: WITH SYNCHRONIZATION (SAFE ACCESS) ===");
bus.resetSeats(); CustomerThread c3 = new CustomerThread(bus, "Charlie", 1, true);
CustomerThread c4 = new CustomerThread(bus, "Diana", 1, true);
c3.start();
c4.start();
}
}