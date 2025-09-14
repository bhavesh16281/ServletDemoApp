package com.bhavesh16281;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletContext;
//import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;
//import java.io.PrintWriter;

@WebServlet("/add") //This annotation is to declare this is a servlet and must be executed for the mentioned path
public class AddServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void service(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		/* This logic is for creating a servlet and performing basic arithmetic operations
		
		int i = Integer.parseInt(request.getParameter("num1"));
		int j = Integer.parseInt(request.getParameter("num2"));
		int result = i+j;
		System.out.println(result);
		PrintWriter out = response.getWriter();
		out.println("result is: "+result);
		
		*/
		
		/* This logic is for calling another servlet from this servlet using Request dispatcher
		int i = Integer.parseInt(request.getParameter("num1"));
		int j = Integer.parseInt(request.getParameter("num2"));
		int result = i+j;
		
		request.setAttribute("result", result);
		RequestDispatcher requestDispatcher = request.getRequestDispatcher("square");
		requestDispatcher.forward(request, response);
		
		*/
		
		
		/* This logic is for calling SquareServlet from this servlet using sendRedirect session object
		int i = Integer.parseInt(request.getParameter("num1"));
		int j = Integer.parseInt(request.getParameter("num2"));
		int result = i+j;
		
		HttpSession session = request.getSession();
		session.setAttribute("result", result);
		
		response.sendRedirect("square");
		*/
		
		/* This logic is for calling SquareServlet from this servlet using sendRedirect cookie object
		int i = Integer.parseInt(request.getParameter("num1"));
		int j = Integer.parseInt(request.getParameter("num2"));
		int result = i+j;
		
		Cookie cookie = new Cookie("result", result+"");
		response.addCookie(cookie);
		response.sendRedirect("square");
		*/
		
		/*This logic is for Servlet COntext to get values set in web.xml file
		
		ServletContext context = getServletContext();
		String myPhone = (String) context.getInitParameter("MyPhone");
		PrintWriter out = response.getWriter();
		out.println("My Phone is "+ myPhone);
		*/
		
		//This logic is for Servlet Config to get values set in web.xml for AddServlet specifically
		
		ServletConfig config =getServletConfig();
		String myPhone = config.getInitParameter("MyPhone");
		PrintWriter out = response.getWriter();
		out.println("My Phone is "+myPhone);
	}


}
