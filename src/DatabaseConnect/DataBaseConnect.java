package DatabaseConnect;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DataBaseConnect{
	
	
	static {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static Connection getconnect() throws SQLException
	{
		
		return DriverManager.getConnection("jdbc:mysql://localhost:3306/liberary", "root", "abhishek@8073");
		
	}

	public static void CloseConnection(Connection con,Statement stmt) throws SQLException {
		
		stmt.close();
		con.close();
	}

}
