import java.sql.*;

public class CreateTable2 {
    public static void main(String[] args) {

        String url = "jdbc:sqlite:test.db";

        try {
            Class.forName("org.sqlite.JDBC");

            try (
                Connection conn = DriverManager.getConnection(url);
                Statement stmt = conn.createStatement();
            ) {

                System.out.println("---- Result Before Query Execution ----");

                ResultSet rs = stmt.executeQuery(
                    "SELECT name FROM sqlite_master WHERE type='table';"
                );

                while (rs.next()) {
                    System.out.println("Table Name : " + rs.getString("name"));
                }
                rs.close();

                stmt.executeUpdate(
                    "CREATE TABLE IF NOT EXISTS PRODUCT_INFO (" +
                    "Product_ID TEXT PRIMARY KEY, " +
                    "Product_Name TEXT, " +
                    "Price INTEGER)"
                );

                System.out.println("---- Result After Query Execution ----");

                rs = stmt.executeQuery(
                    "SELECT name FROM sqlite_master WHERE type='table';"
                );

                while (rs.next()) {
                    System.out.println("Table Name : " + rs.getString("name"));
                }
                rs.close();
            }

        } catch (SQLException ex) {
            System.out.println("SQL Exception : " + ex.getMessage());
            System.out.println("SQL State : " + ex.getSQLState());
            System.out.println("Vendor Code : " + ex.getErrorCode());
        } catch (Exception e) {
			e.printStackTrace();
        }
    }
}
