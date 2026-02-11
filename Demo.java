package in;
import java.sql.*;
public class Demo {
	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","1@Sumathi");
			PreparedStatement pi=c.prepareStatement("INSERT INTO DEMO VALUES(NULL,NULL)");
			pi.executeUpdate();
			pi=c.prepareStatement("INSERT INTO DEMO VALUES('DHARUN','JAVA')");
			pi.executeUpdate();
			PreparedStatement ps=c.prepareStatement("SELECT * FROM DEMO");
			ResultSet rs=ps.executeQuery();
			while(rs.next())
			{
				
				System.out.println(rs.getString(1));
				System.out.println(rs.getString(2));
				
			}
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	

}
