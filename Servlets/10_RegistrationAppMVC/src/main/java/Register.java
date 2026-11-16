import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/Register")
public class Register extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String user_name = request.getParameter("uname");
		String user_email = request.getParameter("uemail");
		String user_password = request.getParameter("upassword");
		String user_company = request.getParameter("ucompany");
		
		Model model = new Model();
		
		model.setUser_name(user_name);
		model.setUser_password(user_password);
		model.setUser_email(user_email);
		model.setUser_company(user_company);
		
		
		int rowsAffected = model.register();
		
		HttpSession session = request.getSession();
		
		session.setAttribute("uname", user_name);
		session.setAttribute("ucompany", user_company);
		
		if(rowsAffected == 0) {
			
			response.sendRedirect("/RegistrationAppMVC/failure.jsp");
			
		} else {
			
			response.sendRedirect("/RegistrationAppMVC/success.jsp");
			
		}
		
	}

}
