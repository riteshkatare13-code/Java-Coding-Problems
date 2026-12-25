import java.sql.*;

public class UPDATETable{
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
			rs = stmt.executeQuery("SELECT * FROM Student");
			System.out.println("---Result Before Updation---");
			while (rs.next()) {
                System.out.println(
                    rs.getString("Student_ID") + " | " +
                    rs.getString("Student_Name") + " | " +
                    rs.getInt("Student_Marks") + " | " +
					rs.getString("Student_Grade")
                );
            }
			stmt.execute("UPDATE STUDENT SET Student_Marks=80, Student_Grade='AB'  WHERE Student_ID='SVN12'");
			rs = stmt.executeQuery("SELECT * FROM Student");
			System.out.println("---Result After Updation---");
			while (rs.next()) {
                System.out.println(
                    rs.getString("Student_ID") + " | " +
                    rs.getString("Student_Name") + " | " +
                    rs.getInt("Student_Marks") + " | " +
					rs.getString("Student_Grade")
                );
			}
        }catch(SQLException ex){
			System.out.println("SQL Exception : "+ex.getMessage());
			System.out.println("SQL State : "+ex.getSQLState());
			System.out.println("Vendor Code : "+ex.getErrorCode());
		}catch(Exception e){
			e.printStackTrace();
			System.out.println("Can't Connect To Database Server...!");
		}
		finally{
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
				}catch(SQLException ex3){ }
			}
		}
	}
}