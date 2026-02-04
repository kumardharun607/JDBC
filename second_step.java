package in;
import java.sql.*;

public class second_step {

	public static void main(String[] args) {
		try {
			//1)Load or register driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//2)Establish connection
			DriverManager.getConnection("jdbc:msql://localhost:3306/ipl_db","root","1@Sumathi");
			System.out.println("Done !!");
		}
		catch(ClassNotFoundException |SQLException e)
		{
			e.printStackTrace();
		}
		
	}
}
