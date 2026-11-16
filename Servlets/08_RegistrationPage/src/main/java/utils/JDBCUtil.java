package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class JDBCUtil {
	
	static {
		
		try 
		{
			Class.forName("org.postgresql.Driver");
		}
		
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}
		
	public static Connection getConnection() throws SQLException{
			
		String url="jdbc:postgresql://localhost:5432/Production";
		String user="postgres";
		String password="Prolim@1234567890";
			
		return DriverManager.getConnection(url, user, password);
			
	}
	
	public static void closeConnection(Connection conn, PreparedStatement pst) throws SQLException{
		
		conn.close();
		pst.close();
	
	}
						
}
