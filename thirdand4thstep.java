package in;
import java.sql.*;
public class thirdand4thstep {

	public static void main(String[] args) {
		try {
			//1)Load or register driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//2)Establish connection
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/ipl_db","root","1@Sumathi");
			System.out.println("Done !!");
			//3)Create Statement
			Statement s=c.createStatement();
			
			//4)Execute query
			s.executeUpdate("INSERT INTO ipl_table VALUES(1,'CSK','YELLOW',5,'DHONI,jaddu')");
			
		}
		catch(ClassNotFoundException |SQLException e)
		{
			e.printStackTrace();
		}
	}
}
