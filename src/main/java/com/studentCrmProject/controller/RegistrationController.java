package com.studentCrmProject.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.studentCrmProject.model.DBServiceimpl;

@WebServlet("/register")
public class RegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	
		RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
	     rd.forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession(false);
	
	try {
		session.setMaxInactiveInterval(5);

	    if(session.getAttribute("email")!=null) {	    
		   String name=request.getParameter("name");
		   String email=request.getParameter("email");
		   String mobile=request.getParameter("mobile");
		
		   DBServiceimpl service=new DBServiceimpl();
	       service.connectDB();
	       service.saveRegistration(name,email,mobile);
	     
	       request.setAttribute("msg","registered successfully");
	       RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
	       rd.forward(request, response);
			
		}else {
			RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
		     rd.forward(request, response);
		}
		
	}catch(Exception e) {
		RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
	     rd.forward(request, response);
	}
	
	}
}

