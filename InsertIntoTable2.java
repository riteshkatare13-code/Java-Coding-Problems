import java.sql.*;

public class InsertIntoTable2{
	public static void main(String args[]){
		Connection conn = null;
		Statement stmt = null;
		ResultSet rs = null;
		try{
			String username = "root";
			String password = "root";
			String url = "jdbc:mysql://localhost:3306/test?useSSL=false&serverTimezone=UTC";
			Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
			conn  = DriverManager.getConnection(url, username, password);
			stmt = conn.createStatement();
			String createTable = """
                CREATE TABLE IF NOT EXISTS Student (
                    Student_ID VARCHAR(20) PRIMARY KEY,
                    Student_Name VARCHAR(50),
                    Student_Marks INT,
                    Student_Grade VARCHAR(20)
                )
            """;
			stmt.executeUpdate(createTable);
			System.out.println("Table Created Successfully...");
			System.out.println("Result After Query Execution...");
			rs = stmt.executeQuery("Select * From Student");
			System.out.println("---Result Before Insertion---");
			while (rs.next()) {
                System.out.println(
                    rs.getString("Student_ID") + " | " +
                    rs.getString("Student_Name") + " | " +
                    rs.getInt("Student_Marks") + " | " +
					rs.getString("Student_Grade")
                );
            }
			stmt.executeUpdate("Insert Into Student values('SVN56', 'Rahul Verma', 88, 'AB')");
			stmt.executeUpdate("Insert Into Student values('SVN58', 'Abhishek Sharma', 89, 'AB')");
			stmt.executeUpdate("Insert Into Student values('SVN60', 'Riya Malhotra', 91, 'AA')");
			stmt.executeUpdate("Insert Into Student values('SVN50', 'Devang Yadav', 90, 'AA')");
			stmt.executeUpdate("Insert Into Student values('SVN12', 'Bhuvan Meshram', 78, 'AC')");
			stmt.executeUpdate("Insert Into Student values('SVN16', 'Chirag Trivedi', 86, 'AB')");
			stmt.executeUpdate("Insert Into Student values('SVN20', 'Diya Gupta', 98, 'AA')");
			rs = stmt.executeQuery("Select * From Student");
			System.out.println("---Result After Insertion---");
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