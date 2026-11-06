

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/Register")
public class RegisterServletApp extends HttpServlet {
	
	public RegisterServletApp() {
		System.out.println("Servlet Object is created internally by the Servlet Container.");
	}
	
	
	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		String username = request.getParameter("uname");
		String city = request.getParameter("city");
		
		System.out.println("Name: " + username + "City "+ city);
		
		response.sendRedirect("/RegisterServletApp/register.jsp");
		
	}

}
