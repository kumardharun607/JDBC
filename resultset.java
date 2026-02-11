package in;
import java.sql.*;
public class resultset {

	public static void main(String[] args)throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","1@Sumathi");
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery("SELECT * FROM books WHERE AUTHOR='DHARUN'");
		String ss="GENRE";
		while(rs.next())
		{
			System.out.println(rs.getInt(1));
			System.out.println(rs.getString(2));
			System.out.println(rs.getString(3));
			System.out.println(rs.getString("Yearpublished"));
			System.out.println(rs.getString("PUBLISHER"));
			System.out.println(rs.getString(ss));
			System.out.println("-----------------------------------------------");
		
		}
		
	}
}
