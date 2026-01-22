package cookieshop.filters;

import java.io.IOException;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;



import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.*;




@WebFilter("/")
public class OAuthFilter extends HttpFilter{
	
	public void doFilter(ServletRequest request,ServletResponse response,FilterChain chain) {
		/*
		 * Check any cookie occures and get the session id ;
		 * If the session was invalid redirect to login
		 * If the session was not , redirect to login and create new session
		 * If the user not already user redirect to sign up ------------------->
		 * After sign up create a session and a cookie and store it in the cookie.
		 * Show the name of the user in the home page.
		 * */
		String path = ((HttpServletRequest)request).getServletPath();
		System.out.println("path ---> "+path);
	    String email = request.getParameter("email");
		String password = request.getParameter("password");
		int userid = -1;
		if (path.equals("/signin")) {
			 userid = checkUserExists(email, password);
			 if(userid == -1 ) {
					((HttpServletRequest)request).setAttribute("status", "failure");
					
				}else {
					
					((HttpServletRequest)request).setAttribute("status", "success");
					((HttpServletRequest)request).setAttribute("userid", userid);
					
				}
			 
			 try {
				chain.doFilter(request, response);
			} catch (IOException | ServletException e) {
				
				e.printStackTrace();
			}
			    
			
		}else if(path.equals("/signup")) {
			 userid = addNewUser(email,password);
			// createCookie(userid,request);
			 
		}else {
		Cookie[] arr = ((HttpServletRequest)request).getCookies();
		boolean isValidSession = false;
		if(arr != null) {
		for (Cookie cookie : arr) {
			if(cookie.getName().equals("JSESSIONID"))
			{
				 isValidSession=validateSessionId(request,cookie.getValue());
				 
				 if(isValidSession) {
					 try {
						chain.doFilter(request, response);
					 } catch (IOException | ServletException e) {
						
						e.printStackTrace();
					 }
				 }else {
					
					 
					 try {
						((HttpServletResponse) response).sendRedirect("./signin.html");
					 } catch (IOException e) {
						
						e.printStackTrace();
					 }
				 }
			}
			
			
		}
		
	}else {
		try {
			((HttpServletResponse)response).sendRedirect("./signin.html");
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
		}
	}

	private void validateSiginUser(int userid, ServletRequest request,ServletResponse response,FilterChain chain) {
		
		
		
		
	}

	private void updateCookie(ServletRequest request) {
	  HttpSession session = ((HttpServletRequest)request).getSession();
		
	}

	

	private int addNewUser(String email, String password) {
		try {
			//TODO add new user and set the user id ,update the session table,update the session to the user and show the user name with email
			PreparedStatement ps = DriverManager.getConnection("jdbc:mysql://localhost:3306/kadal", "Arya", "Arya@123").prepareStatement("INSERT INTO user_credentials values(?,?,?);",Statement.RETURN_GENERATED_KEYS);
			ps.setInt(1,0);
			ps.setString(2, email);
			ps.setString(3, password);
			int cols = ps.executeUpdate();
			
			ResultSet rs = ps.getGeneratedKeys();
			rs.next();
			
			int userid = rs.getInt(1);
			System.out.println("signup"+userid);
			
			return userid;
			}catch(SQLException e) {
				e.printStackTrace();
			}
				return -1;
	}

	private int checkUserExists(String email, String password) {
		
		try {
			PreparedStatement ps = DriverManager.getConnection("jdbc:mysql://localhost:3306/kadal", "Arya", "Arya@123").prepareStatement("SELECT user_id FROM user_credentials WHERE email = ? AND password = ?");
			ps.setString(1, email);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("signin"+ rs.getInt(1));
				return rs.getInt(1);
			}
				}catch(Exception e) {
					
				}
			return -1;
			
			}
		
	

	private boolean validateSessionId(ServletRequest request,String sessionId) {
		HttpSession session = ((HttpServletRequest) request).getSession();
		boolean isValid = session.getId().equals(sessionId);
		System.out.println("Session Id - "+isValid);
		return isValid;
	}
	
	
	
	
	
}