package com.inmakes;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CalculateBMIServlet extends HttpServlet {
	
	public void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException{
		
		float x=(float) request.getAttribute("x");
		int y=(int) request.getAttribute("y");
		String fname=(String) request.getAttribute("fname");
		String lname=(String) request.getAttribute("lname");
		
		
		float bmi=y/x;
		
		PrintWriter p=response.getWriter();
		p.println("<html><body bgcolor='blue'>");
		p.println("Hello "+fname+" "+lname+" your BMI is "+bmi);
		p.println("</body></html>");
	}

}
