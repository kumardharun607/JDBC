package in;
import java.sql.*;

public class Firststep2nd_way {
	public static void main(String[] args) {
		
		try {
			//Load or register driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			System.out.println("Done !!!");
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}

}
