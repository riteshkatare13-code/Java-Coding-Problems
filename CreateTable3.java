import java.sql.*;

public class CreateTable3{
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
			rs = stmt.executeQuery("SHOW TABLES");
			System.out.println("---Result Before Query Execution---");
			while(rs.next()) {
                System.out.println("Table Name : " + rs.getString(1));
            }
			stmt.execute("Create Table Product_Info(Product_ID varchar(20) primary key, Product_Name varchar(50), Price Integer)");
			rs = stmt.executeQuery("SHOW TABLES");
			System.out.println("---Result After Query Execution---");
			while(rs.next()) {
                System.out.println("Table Name : " + rs.getString(1));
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