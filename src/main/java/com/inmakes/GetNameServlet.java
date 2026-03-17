package com.inmakes;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class GetNameServlet extends HttpServlet
{
	
	/*
	 * public void service(HttpServletRequest request,HttpServletResponse response)
	 * throws IOException {
	 * 
	 * String first_name = request.getParameter("fname"); String last_name =
	 * request.getParameter("lname"); int age
	 * =Integer.parseInt(request.getParameter("age"));
	 * 
	 * System.out.println("Hello "+first_name+" "+last_name+" you are "+age);
	 * 
	 * PrintWriter p=response.getWriter();
	 * p.println("Hello "+first_name+" "+last_name+" you are "+age); }
	 * 
	 * 
	 */	public void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException{
		String first_name = request.getParameter("fname");
		String last_name = request.getParameter("lname");
		int age = Integer.parseInt(request.getParameter("age"));
		
		float height = (float) Double.parseDouble(request.getParameter("height"));
		int weight = Integer.parseInt(request.getParameter("weight"));
		
		float x=height * height;
		
		request.setAttribute("x",x);
		request.setAttribute("y",weight);
		request.setAttribute("fname",first_name);
		request.setAttribute("lname",last_name);
		
		//System.out.println("Hello "+first_name+" "+last_name+" you are "+age);
		
		//request dispatcher and Redirect to call one servlet from another
	
		RequestDispatcher rd= request.getRequestDispatcher("bmi");
		rd.forward(request, response);
	}
	/*
	 * public void doPost(HttpServletRequest request,HttpServletResponse response)
	 * throws IOException{ String first_name = request.getParameter("fname"); String
	 * last_name = request.getParameter("lname"); int age =
	 * Integer.parseInt(request.getParameter("age"));
	 * 
	 * System.out.println("Hello "+first_name+" "+last_name+" you are "+age);
	 * 
	 * PrintWriter p=response.getWriter();
	 * p.println("Hello "+first_name+" "+last_name+" you are "+age); }
	 */
}
