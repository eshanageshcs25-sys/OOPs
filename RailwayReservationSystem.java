import java.util.InputMismatchException;
import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
public SeatAlreadyBookedException(String message) {
super(message);
}
}
class Reservation {
private boolean[] seats = new boolean[10];
public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException {
if (seatNumber < 1 || seatNumber > seats.length) {
throw new IllegalArgumentException("Invalid seat number! Please choose between 1 and " + seats.length + ".");
}
if (seats[seatNumber - 1]) {
throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked.");
}
seats[seatNumber - 1] = true;
System.out.println("Success: Seat " + seatNumber + " has been reserved.");
}
}
public class RailwayReservationSystem {
public static void main(String[] args) {
Scanner scanner = new Scanner(System.in);
Reservation reservation = new Reservation();
boolean continueBooking = true;
while (continueBooking) {
boolean isSuccess = false;
System.out.print("\nEnter seat number to reserve (1-10) or 0 to exit: ");
try {
int seatNum = scanner.nextInt();
if (seatNum == 0) {
System.out.println("Exiting reservation system.");
break;
}
reservation.reserveSeat(seatNum);
isSuccess = true;
} 
catch (InputMismatchException e) {
System.out.println("Error: Incorrect input format. Please enter a valid integer.");
scanner.next(); 
} 
catch (IllegalArgumentException e) {
System.out.println("Error: " + e.getMessage());
} 
catch (SeatAlreadyBookedException e) {
System.out.println("Booking Failed: " + e.getMessage());
} 
catch (Exception e) {
System.out.println("An unexpected error occurred: " + e.getMessage());
} 
finally {
if (isSuccess) {
System.out.println("[Transaction Status: COMPLETED SUCCESSFULLY]");
} 
else {
System.out.println("[Transaction Status: TERMINATED / INCOMPLETE]");
}
}
}
scanner.close();
}
}
