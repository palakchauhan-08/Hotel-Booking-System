import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        Connection conn = null;

        try {
            String url = "jdbc:mysql://localhost:3306/hotel";
            String username = "root";
            String password = "palak08";

            conn = DriverManager.getConnection(url, username, password);

        } catch (Exception e) {
            System.out.println(e);
        }

        return conn;
    }
}
