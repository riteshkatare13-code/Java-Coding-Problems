import java.sql.*;

public class FetchTable {
    public static void main(String[] args) {

        String url = "jdbc:sqlite:test.db";

        try {
            Class.forName("org.sqlite.JDBC");

            try (
                Connection conn = DriverManager.getConnection(url);
                Statement stmt = conn.createStatement();
            ) {

                //System.out.println("---- Result Before Query Execution ----");
				
				String insertSQL =
                     "INSERT OR IGNORE INTO PRODUCT_INFO(Product_ID, Product_Name, Price) VALUES (?, ?, ?)";

                PreparedStatement ps = conn.prepareStatement(insertSQL);

                ps.setString(1, "PID14");
                ps.setString(2, "Laptop");
                ps.setInt(3, 180000);
                ps.executeUpdate();

                ps.close();
				
				stmt.executeUpdate(
                    "DELETE FROM PRODUCT_INFO WHERE Product_ID = 'P001'"
                );
                ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM PRODUCT_INFO"
                );

                System.out.println("ID | Name | Price");
                System.out.println("------------------");

                while (rs.next()) {
                    System.out.println(
                        rs.getString("Product_ID") + " | " +
                        rs.getString("Product_Name") + " | " +
                        rs.getInt("Price")
                    );
				}
                rs.close();
			}

        }catch (Exception e) {
			e.printStackTrace();
        }
    }
}
