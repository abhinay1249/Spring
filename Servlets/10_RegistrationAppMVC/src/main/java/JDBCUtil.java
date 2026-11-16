import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class JDBCUtil {
	
	static {
		
		try{
			Class.forName("org.postgresql.Driver");
		} 
		
		catch (ClassNotFoundException e){
			e.printStackTrace();
		}
		
	}
	
	public static Connection get_Connection() throws SQLException{
		
		String url = "jdbc:postgresql://localhost:5432/Production";
		String username = "postgres";
		String password = "Prolim@1234567890";
	
		return DriverManager.getConnection(url,username, password);
		
	}
	
	public static void close_Connection(Connection connect, PreparedStatement pstmt) {
		
		try {
			
			if(connect != null) {
				connect.close();
			}
			
			if(pstmt != null) {
				pstmt.close();
			}
			
		} 
		
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		
	}
	
}
