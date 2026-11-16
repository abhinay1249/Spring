import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Model {
	
	private String user_name;
	private String user_email;
	private String user_password;
	private String user_company;
	
	private Connection connect;
	private PreparedStatement pstmt;
	private int rowsAffected;
	
	
	public String getUser_name() {
		return user_name;
	}
	
	public void setUser_name(String user_name) {
		this.user_name = user_name;
	}
	
	public String getUser_email() {
		return user_email;
	}
	
	public void setUser_email(String user_email) {
		this.user_email = user_email;
	}
	
	public String getUser_password() {
		return user_password;
	}
	
	public void setUser_password(String user_password) {
		this.user_password = user_password;
	}
	
	public String getUser_company() {
		return user_company;
	}
	
	public void setUser_company(String user_company) {
		this.user_company = user_company;
	}
	
	public int register() {
		
		try {
		
			connect = JDBCUtil.get_Connection();
			
			String sql = "INSERT INTO SERVLET.USERS_REGISTRATION(user_name, user_password, user_email, user_company) VALUES(?,?,?,?);";
			
			pstmt = connect.prepareStatement(sql);
			
			pstmt.setString(1, user_name);
			pstmt.setString(2, user_email);
			pstmt.setString(3, user_password);
			pstmt.setString(4, user_company);
			
			rowsAffected = pstmt.executeUpdate();
			
		}
		
		catch (SQLException e) {
			e.printStackTrace();
		}
		
		finally {
			JDBCUtil.close_Connection(connect, pstmt);
		}
		
		return rowsAffected;
		
	}
		
}
