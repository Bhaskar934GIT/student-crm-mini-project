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

@WebServlet("/students")
public class ViewStudentController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public ViewStudentController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {	
		//RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
	    //rd.forward(request, response);
		
		HttpSession session = request.getSession(false);
 try {
	 session.setMaxInactiveInterval(5);

	 if(session.getAttribute("email")!=null) {
	     
	     DBServiceimpl service=new DBServiceimpl();
	     service.connectDB();
	     ResultSet result=service.getStudents();
	     
	     request.setAttribute("result",result); 
	     RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/list_students.jsp");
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
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

	}
}

