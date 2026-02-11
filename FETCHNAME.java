package in;
import java.sql.*;
public class FETCHNAME {

	public static void main(String[] args)throws Exception {
		String ss="GENRE";
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","1@Sumathi");
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery("SELECT * FROM BOOKS WHERE ID=2");
		if(rs.next())
		{
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getString("Yearpublished"));
			System.out.println(rs.getString("PUBLISHER"));
			System.out.println(rs.getString(ss));
			System.out.println("-----------------------------------------------");
		}
		else {
			System.out.println("Data not found!!...");
		}
		
		
	}
}
