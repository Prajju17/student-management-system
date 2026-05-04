package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

import service.StudentService;

public class ViewStudentsServlet extends HttpServlet {
	
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
    	res.setContentType("text/html");
    	
        ResultSet rs = new StudentService().getAllStudents();

        PrintWriter out = res.getWriter();
        
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f4f6f8; }");
        out.println("h2 { text-align: center; }");
        out.println("table { border-collapse: collapse; width: 60%; margin: auto; background: white; }");
        out.println("th, td { padding: 10px; text-align: center; border: 1px solid #ddd; }");
        out.println("th { background-color: #333; color: white; }");
        out.println("a { text-decoration: none; color: blue; font-weight: bold; }");
        out.println("a:hover { color: red; }");
        out.println("</style>");

        out.println("<h2>Student List</h2>");
        out.println("<table>");
        out.println("<tr><th>ID</th><th>Name</th><th>Marks</th><th>Action</th></tr>");

        try {
            while(rs.next()){
            	out.println(
            		    "<tr>" +
            		    "<td>" + rs.getInt("id") + "</td>" +
            		    "<td>" + rs.getString("name") + "</td>" +
            		    "<td>" + rs.getDouble("marks") + "</td>" +
            		    "<td>" +
            		    "<a href='editStudent?id=" + rs.getInt("id") + "'>Edit</a> | " +
            		    "<a href='deleteStudent?id=" + rs.getInt("id") + "'>Delete</a>" +
            		    "</td>" +
            		    "</tr>"
            		);
            }
            out.println("</table>");
        } catch(Exception e){
            e.printStackTrace();
        }
    }
}