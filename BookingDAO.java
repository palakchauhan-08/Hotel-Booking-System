import java.sql.*;
import java.util.Scanner;

public class BookingDAO {

    static Scanner sc = new Scanner(System.in);

    // CREATE
    public static void createBooking() {
        try {
            Connection conn = DBConnection.getConnection();

            System.out.print("Enter Booking ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Customer Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Room Number: ");
            int room = sc.nextInt();

            System.out.print("Enter Days: ");
            int days = sc.nextInt();

            String sql = "INSERT INTO bookings VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, room);
            ps.setInt(4, days);

            ps.executeUpdate();

            System.out.println("Booking Added");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // READ
    public static void viewBookings() {
        try {
            Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();

            ResultSet rs = st.executeQuery("SELECT * FROM bookings");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("booking_id") + " "
                                + rs.getString("customer_name") + " "
                                + rs.getInt("room_number") + " "
                                + rs.getInt("days")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE
    public static void updateBooking() {
        try {
            Connection conn = DBConnection.getConnection();

            System.out.print("Enter booking id to update: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter new name: ");
            String name = sc.nextLine();

            String sql = "UPDATE bookings SET customer_name=? WHERE booking_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, name);
            ps.setInt(2, id);

            ps.executeUpdate();

            System.out.println("Booking Updated");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // DELETE
    public static void deleteBooking() {
        try {
            Connection conn = DBConnection.getConnection();

            System.out.print("Enter booking id to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM bookings WHERE booking_id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);
            ps.executeUpdate();

            System.out.println("Booking Deleted");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
