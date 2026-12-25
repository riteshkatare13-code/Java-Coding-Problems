import java.sql.*;

public class InsertIntoTable{
	public static void main(String args[]){
		Connection conn = null;
		Statement stmt = null;
        ResultSet rs = null;	
		try{
			String username = "root";
			String password = "root";
			String url = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC";
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn = DriverManager.getConnection(url, username, password);
			stmt = conn.createStatement();
			rs = stmt.executeQuery("SELECT * FROM PRODUCT_INFO");
			System.out.println("---Result Before Query Execution---");
			while (rs.next()) {
                System.out.println(
                    rs.getString("Product_ID") + " | " +
                    rs.getString("Product_Name") + " | " +
                    rs.getInt("Price")
                );
            }
			stmt.execute("Insert Into PRODUCT_INFO values('PID562', 'Java_Software', 100000)");
			stmt.execute("Insert Into PRODUCT_INFO values('PID567', 'Python_Software', 400000)");
			stmt.execute("Insert Into PRODUCT_INFO values('PID569', 'Ruby_Software', 700000)");
			stmt.execute("Insert Into PRODUCT_INFO values('PID570', 'Lambda_Software', 1000000)");
			rs = stmt.executeQuery("SELECT * FROM PRODUCT_INFO");
			System.out.println("---Result After Query Execution---");
			while (rs.next()) {
                System.out.println(
                    rs.getString("Product_ID") + " | " +
                    rs.getString("Product_Name") + " | " +
                    rs.getInt("Price")
                );
            }
		}catch(SQLException ex){
		    System.out.println("SQL Exception : "+ex.getMessage());
		    System.out.println("SQL State : "+ex.getSQLState());
			System.out.println("Vendor code : "+ex.getErrorCode());
		}catch(Exception e){
			System.err.println("Can't Connect to Database Server");
		} finally{
		    if (rs != null){
			   try{
			       rs.close();
				}catch(SQLException ex1){ }
			}
			if (stmt != null){
			    try{
				    stmt.close();
				}catch(SQLException ex2){ }
			}
			if (conn != null){
				try{
					conn.close();
					System.out.println("Database Connection Terminated...!");
				}catch(Exception e){      }
			}
		}
	}
}