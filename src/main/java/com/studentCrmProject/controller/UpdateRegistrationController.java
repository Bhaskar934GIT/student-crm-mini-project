package com.studentCrmProject.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

import com.studentCrmProject.model.DBServiceimpl;

@WebServlet("/updateReq")
public class UpdateRegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String mobile=request.getParameter("mobile");
	
		 request.setAttribute("name",name);  
	     request.setAttribute("email",email);  
	     request.setAttribute("mobile",mobile); 
	     
	     RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/update_registration.jsp");
	     rd.forward(request, response);
	     
	     }

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session=request.getSession(false);
	try {
	
		session.setMaxInactiveInterval(10);
	
	  if(request.getAttribute("email")!=null) {
		
	    String name=request.getParameter("name");
		String email=request.getParameter("email");
		String mobile=request.getParameter("mobile");
		
		
		 DBServiceimpl service=new DBServiceimpl();
	     service.connectDB();
	     service.updateRegistration(name,email,mobile);
	     
	     request.setAttribute("name",""); 
	     request.setAttribute("email","");  
	     request.setAttribute("mobile","");
	     
	     request.setAttribute("msg", " mobile number updated successfully");
	     RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/update_registration.jsp");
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

