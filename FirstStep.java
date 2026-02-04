package in;
import java.sql.*;
public class FirstStep {

	public static void main(String[]args)
	{
		                           
	
	//Load or register driver
	try {
		Driver d=new com.mysql.cj.jdbc.Driver();
		DriverManager.registerDriver(d);
		System.out.println("Done !!!!!");
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
	
 }
}
