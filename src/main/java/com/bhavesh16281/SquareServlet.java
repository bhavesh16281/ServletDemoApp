package com.bhavesh16281;

import java.io.IOException;
import java.io.PrintWriter;
//import java.util.Iterator;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;

public class SquareServlet extends HttpServlet{

	private static final long serialVersionUID = 1L;

	public void service(HttpServletRequest request,HttpServletResponse response) {
		
		/* This logic is for accepting and processing the request from AddServlet using RequestDispatcher

		PrintWriter out;
		
		int result = (int) request.getAttribute("result");
		System.out.println(result);
		try {
			out = response.getWriter();
			out.println("Square of the number "+ result+ " is: "+(result*result));

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		*/
		
		
		/*This logic is for accepting and processing the response object as request object from AddServlet using sendRedirect session object
		HttpSession session = request.getSession();
		session.getAttribute("result");
		
		int result = (int) session.getAttribute("result");
		
		try {
			PrintWriter out = response.getWriter();
			out.println("Square of the number "+ result+ " is: "+(result*result));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		*/
		
		//This logic is for accepting and processing the response object as request object from AddServlet using sendRedirect cookie object
		
		int result = 0;
		Cookie cookies[] = request.getCookies();
		
		for (Cookie c:cookies) {
			if(c.getName().equals("result")) {
				result = Integer.parseInt(c.getValue());
			}
			
		}
		try {
			PrintWriter out = response.getWriter();
			out.println("Square of the number "+ result+ " is: "+(result*result));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}
	
}
