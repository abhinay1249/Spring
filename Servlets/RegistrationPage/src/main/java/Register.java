import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import utils.JDBCUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/Register")
public class Register extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String user_name = request.getParameter("uname");
		String user_password = request.getParameter("upassword");
		String user_email = request.getParameter("uemail");
		String user_company = request.getParameter("ucompany");
		
		Connection connect = null;
		PreparedStatement pst = null;
		
		try 
		{
			connect = JDBCUtil.getConnection();
			
			String sql = "INSERT INTO SERVLET.USERS_REGISTRATION (user_name, user_password, user_email, user_company) VALUES (?,?,?,?);";
					
			pst =  connect.prepareStatement(sql);
			
			pst.setString(1, user_name);
			pst.setString(2, user_password);
			pst.setString(3, user_email);
			pst.setString(4, user_company);
			
			
			int rowsAffected = pst.executeUpdate();
			
			PrintWriter writer = response.getWriter();
			
			switch(rowsAffected) {
				case 0 -> writer.println("<h1> Registration Failed </h1>");
				default -> writer.println("<h1> Registration Success </h1>");
			}
			
		}
		
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		

		try 
		{
			JDBCUtil.closeConnection(connect, pst);
		} 
		catch (SQLException e) 
		{
			e.printStackTrace();
		}
		
	}

}
