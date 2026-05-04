package service;

import java.sql.*;
import model.Student;

public class StudentService {
	public void addStudent(Student s) {
		try {
			Connection con = DBConnection.getConnection();
			PreparedStatement ps = con.prepareStatement("INSERT INTO students VALUES(?,?,?)");
			
			ps.setInt(1,s.getId());
			ps.setString(2,s.getName());
			ps.setDouble(3,s.getMarks());
			
			ps.executeUpdate();
			
		} catch (SQLException e) {
			e.printStackTrace();
		}	
	}
	
	public ResultSet getAllStudents(){
	    try{
	        Connection con = DBConnection.getConnection();
	        Statement st = con.createStatement();
	        return st.executeQuery("SELECT * FROM students");
	    }catch(Exception e){
	        e.printStackTrace();
	    }
	    return null;
	}

	public void deleteStudent(int id) {
		try{
	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "DELETE FROM students WHERE id=?"
	        );

	        ps.setInt(1, id);
	        ps.executeUpdate();

	    }catch(Exception e){
	        e.printStackTrace();
	    }
	}

	public void updateStudent(int id, String name, double marks) {
		try{
	        Connection con = DBConnection.getConnection();

	        PreparedStatement ps = con.prepareStatement(
	            "UPDATE students SET name=?, marks=? WHERE id=?"
	        );

	        ps.setString(1, name);
	        ps.setDouble(2, marks);
	        ps.setInt(3, id);

	        ps.executeUpdate();

	    }catch(Exception e){
	        e.printStackTrace();
	    }
	}
}
