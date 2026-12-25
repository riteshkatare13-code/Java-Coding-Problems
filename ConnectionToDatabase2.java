import java.sql.*;

public class ConnectionToDatabase2 {
    public static void main(String args[]) {
        Connection conn = null;
        try {
            String url = "jdbc:sqlite:test.db";

            // Load SQLite driver
            Class.forName("org.sqlite.JDBC");

            // SQLite does NOT need username/password
            conn = DriverManager.getConnection(url);

            System.out.println("Database Connection Established");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (conn != null) {
                try {
                    conn.close();
                    System.out.println("Database Connection Terminated");
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
