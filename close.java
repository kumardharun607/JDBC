package in;
import java.sql.*;
import java.sql.DriverManager;

public class close {
	public static void main(String[] args) {
		Connection c=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			c=DriverManager.getConnection("jdbc:mysql://localhost/","root","1@Sumathi");
			PreparedStatement ps=c.prepareStatement("INSERT INTO IPL_TABLE VALUES(3,'RCB','RED',1,'VIRAT','ROHIT')");
			ps.executeUpdate();
			System.out.println("Data Saved!!...");
			
			
		}catch(SQLException |ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		finally
		{
			try {
			if(c!=null)
			{
				c.close();
				System.out.println("Connection closed");
			}
			}catch (SQLException e)
			{
				System.out.println("Invalid data..");
			}
		}
	}

}
