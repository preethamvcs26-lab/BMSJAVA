import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {

    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {

    private boolean[] booked = new boolean[11];

    void reserveSeat(int seatNumber)
            throws SeatAlreadyBookedException {

        if (seatNumber < 1 || seatNumber > 10) {
            throw new IllegalArgumentException(
                "Invalid seat number. Choose between 1 and 10.");
        }

        if (booked[seatNumber]) {
            throw new SeatAlreadyBookedException(
                "Seat " + seatNumber + " is already booked.");
        }

        booked[seatNumber] = true;

        System.out.println("Seat " + seatNumber
                + " booked successfully.");
    }
}

public class RailwayReservation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Reservation reservation = new Reservation();

        try {

            System.out.print("Enter seat number (1-10): ");
            int seat = Integer.parseInt(sc.nextLine());

            reservation.reserveSeat(seat);

            System.out.print("Enter the same seat number again: ");
            int secondSeat = Integer.parseInt(sc.nextLine());

            reservation.reserveSeat(secondSeat);

        } catch (NumberFormatException e) {

            System.out.println(
                "Incorrect input. Please enter a whole number.");

        } catch (IllegalArgumentException e) {

            System.out.println(e.getMessage());

        } catch (SeatAlreadyBookedException e) {

            System.out.println("Booking error: " + e.getMessage());

        } finally {

            System.out.println("Transaction completed.");

            System.out.println("Name: Preetham V");
            System.out.println("USN : 1BM26CS537-T");

            sc.close();
        }
    }
}