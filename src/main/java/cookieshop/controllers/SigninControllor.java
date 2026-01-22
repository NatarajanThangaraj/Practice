package cookieshop.controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;


@WebServlet("/signin")
public class SigninControllor extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String message = (String) request.getAttribute("status");
	    String userId = (String) request.getAttribute("userid");
	    if(message.equals("success")) {
	    	//update cookie and redirect to home page
	    	updateCookie(userId,request);
	    	
	    }else {
	    	request.getRequestDispatcher("/signin.html").forward(request, response);
	    	// redirect to login page
	    }
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}
    private void updateCookie(String userid,HttpServletRequest request) {
    	HttpSession session = request.getSession();
    	Cookie[] arr = request.getCookies();
    	for (Cookie cookie:arr) {
    		
    	}
    	
    };
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}
