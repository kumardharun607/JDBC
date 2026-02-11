package in;
import java.sql.*;
import java.util.*;
public class Dynamic_fetch_from_sql {

	static Scanner sc=new Scanner(System.in);
	public static void main(String[] args) {
		System.out.println("Enter a name:");
		String name=sc.nextLine();
		int n1=1;
		int n2=2;
		int n3=5;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/ipl_db","root","1@Sumathi");
			//PreparedStatement s=c.prepareStatement("SELECT * FROM IPL_TABLE WHERE TNAME='rcb'");
			//s.setString(1, name);
			PreparedStatement s=c.prepareStatement("SELECT * FROM IPL_TABLE WHERE TNAME=?");
			s.setString(1, name);
			ResultSet rs=s.executeQuery();
			while(rs.next())
			{
				System.out.println("Tid :"+rs.getInt(1));
				System.out.println("TName :"+rs.getString(2));
				System.out.println("TColor :"+rs.getString(3));
				System.out.println("T_No_of_cups :"+rs.getInt(4));
				System.out.println("TPlayers :"+rs.getString(5));
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
