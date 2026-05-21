package com.studentCrmProject.model;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DBServiceimpl implements DBService {

	private Connection con;
	private Statement stmnt;
	
	@Override
	public void connectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con=DriverManager.getConnection("jdbc:mysql://localhost:3306/studentcrm","root","MySql@123");
			stmnt=con.createStatement();
			
				
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean verifyLogin(String email, String password) {
	 try {
		 ResultSet res=stmnt.executeQuery("select * from login where email='"+email+"' and password='"+password+"'");
	     return res.next();
	 }catch(Exception e) {
		 e.printStackTrace();
	 }
		return false;
	}

	public void saveRegistration(String name, String email, String mobile) {
		try {
			stmnt.executeUpdate("insert into registration values('"+name+"','"+email+"','"+mobile+"')");
		} catch (Exception e) {
			e.printStackTrace();
		}	
	}

	public ResultSet getStudents() {
		try {
			 ResultSet result=stmnt.executeQuery("select * from registration ");
			return result;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	public void deleteRegistration(String email) {
		try {
			stmnt.executeUpdate("delete from registration where email='"+email+"'");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	public void updateRegistration(String name,String email,String mobile) {
		try {
			stmnt.executeUpdate("update registration set mobile='"+mobile+"',name='"+name+"' where email='"+email+"'");
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
