package com.studentCrmProject.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.Collection;

import com.studentCrmProject.model.DBService;
import com.studentCrmProject.model.DBServiceimpl;


@WebServlet("/login")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
          String email=request.getParameter("email");
          String password=request.getParameter("pwd");
         
          DBServiceimpl service=new DBServiceimpl();
          service.connectDB();
          boolean status=service.verifyLogin(email, password);
          
          if(status) {
        	  HttpSession session = request.getSession(true);
        	  session.setAttribute("email", email);
        	  
        	  RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
              rd.forward(request, response);
        	  
          }else {
        	  //sends error message to the index.jsp page
        	  request.setAttribute("status","invalid..username/password");
              RequestDispatcher rd=request.getRequestDispatcher("index.jsp");
              rd.forward(request, response);
          }
          }
	}
