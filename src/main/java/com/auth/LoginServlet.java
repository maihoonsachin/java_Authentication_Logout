package com.auth;

import java.io.IOException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Login")
public class LoginServlet extends HttpServlet 
{
	public void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException
	{
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		if("admin".equals(username) && "Sac@123".equals(password))
		{
			HttpSession session = req.getSession();
			session.setAttribute("user", username);
			
			res.sendRedirect("welcome.jsp");
		}
		else
			res.sendRedirect("error.jsp");
			
	}
}
	
