package com.studentCrmProject.model;

import java.sql.ResultSet;

public interface DBService {
	 
	public void connectDB();//connect to db
	public boolean verifyLogin(String email,String password);
	public void saveRegistration(String name, String email, String mobile);
	public ResultSet getStudents();
	public void deleteRegistration(String email);
	public void updateRegistration(String name,String email,String mobile);

}
