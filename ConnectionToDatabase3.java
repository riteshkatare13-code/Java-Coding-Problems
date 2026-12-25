import java.sql.*;

public class ConnectionToDatabase3{
	public static void main(String args[]){
		Connection conn = null;
		try{
			String username = "root";
			String password = "root";
			String url = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC";
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn = DriverManager.getConnection(url, username, password);
			System.out.println("Database Conection Established...!");
		}catch(Exception e){
			System.err.println("Can't Connect to Database Server");
		} finally{
			if (conn != null){
				try{
					conn.close();
					System.out.println("Database Connection Terminated...!");
				}catch(Exception e){      }
			}
		}
	}
}