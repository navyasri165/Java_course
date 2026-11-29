import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() {

        Connection con = null;

        try {

            String url = "jdbc:mysql://localhost:3306/c_db";
            String username = "root";
            String password = "navya@2005";

            con = DriverManager.getConnection(
                url, username, password
            );

            System.out.println("Database Connected Successfully!");

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return con;
    }
}