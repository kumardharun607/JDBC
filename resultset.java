package in;
import java.sql.*;
public class resultset {

	public static void main(String[] args)throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/book_db","root","1@Sumathi");
		Statement s=c.createStatement();
		ResultSet rs=s.executeQuery("SELECT * FROM books");
		
		for(int i=0;i<=10;i++)
		{
			System.out.println(rs.next());
		}
	}
}
