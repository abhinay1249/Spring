import java.io.*;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/FirstServlet")
public class FirstServlet extends HttpServlet {

	public void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		System.out.println("Control in First Servlet");
		
		String username = request.getParameter("uname");
		String city = request.getParameter("city");
		
		RequestDispatcher requestdispatch = request.getRequestDispatcher("/SecondServlet");
		
//		requestdispatch.forward(request, response);
		requestdispatch.include(request, response);
		
		PrintWriter writer = response.getWriter();
		
		writer.println("<h1> Respone from Servlet One</h1>");
		writer.close();
		System.out.println("Control Back in First Servlet");
		
	}

}
