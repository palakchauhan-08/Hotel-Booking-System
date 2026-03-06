import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {

            System.out.println("\n1. Add Booking");
            System.out.println("2. View Booking");
            System.out.println("3. Update Booking");
            System.out.println("4. Delete Booking");
            System.out.println("5. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                case 1: BookingDAO.createBooking(); break;
                case 2: BookingDAO.viewBookings(); break;
                case 3: BookingDAO.updateBooking(); break;
                case 4: BookingDAO.deleteBooking(); break;
                case 5: System.exit(0);
                default: System.out.println("Invalid choice");

            }
        }
    }
}