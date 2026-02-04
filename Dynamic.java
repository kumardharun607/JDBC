package in;
import java.util.*;
import java.sql.*;
public class Dynamic {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		/*-----------UPDATE-------------------------
		 * System.out.println("Enter a id:");
		int id=sc.nextInt();
		
		System.out.println("Enter a Tname:");
		String tname=sc.next();
		System.out.println("Enter a tcolor:");
		String Tcolor=sc.next();
		System.out.println("Enter a No_Of_Cups:");
		int cups=sc.nextInt();
		System.out.println("Enter a Players:");
		String players=sc.next();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/ipl_db","root","1@Sumathi");
			PreparedStatement p=c.prepareStatement("INSERT INTO IPL_TABLE VALUES(?,?,?,?,?)");
			
			p.setInt(1, id);
			p.setString(2, tname);
			p.setString(3, Tcolor);
			
		    p.setInt(4, cups);
			p.setString(5, players);
			p.executeUpdate();
			System.out.println("Done!!!");
			
		}catch(ClassNotFoundException | SQLException e)
		{
			e.printStackTrace();
		}
		-------------------------------------------------*/
	/* -----------------UPDATE-------------------------------
		 System.out.println("Enter a id:");
		int id=sc.nextInt();
		System.out.println("Enter a tcolor:");
		String Tcolor=sc.next();
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/ipl_db","root","1@Sumathi");
			
			PreparedStatement p=c.prepareStatement("UPDATE IPL_TABLE SET TCOLOR=? WHERE TID=? ");
			p.setInt(2, id);
			
			p.setString(1, Tcolor);
			

			p.executeUpdate();
			System.out.println("Done!!!");
			
		}catch(ClassNotFoundException | SQLException e)
		{
			e.printStackTrace();
		}
		-------------------------------------------------------------------------*/
		System.out.println("Enter a id:");
		int id=sc.nextInt();
		
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/ipl_db","root","1@Sumathi");
			
			PreparedStatement p=c.prepareStatement("DELETE FROM IPL_TABLE WHERE TID=? ");
			p.setInt(1, id);
			
			
			

			p.executeUpdate();
			System.out.println("Done!!!");
			
		}catch(ClassNotFoundException | SQLException e)
		{
			e.printStackTrace();
		}
	}
}
