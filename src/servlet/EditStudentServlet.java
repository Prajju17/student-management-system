package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;
import java.sql.*;

import service.DBConnection;

public class EditStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        res.setContentType("text/html");

        int id = Integer.parseInt(req.getParameter("id"));

        PrintWriter out = res.getWriter();
        
        out.println("<style>");
        out.println("body { font-family: Arial; background-color: #f4f6f8; text-align: center; }");
        out.println("form { background: white; padding: 20px; display: inline-block; margin-top: 50px; border-radius: 8px; }");
        out.println("input { padding: 8px; margin: 10px; width: 200px; }");
        out.println("button { padding: 10px 20px; background: #333; color: white; border: none; cursor: pointer; }");
        out.println("button:hover { background: #555; }");
        out.println("</style>");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if(rs.next()){
                out.println("<h2>Edit Student</h2>");
                out.println("<form action='updateStudent' method='post'>");

                out.println("ID: <input type='number' name='id' value='" + rs.getInt("id") + "' readonly><br><br>");
                out.println("Name:<br><input type='text' name='name' value='" + rs.getString("name") + "'><br>");
                out.println("Marks: <br><input type='number' name='marks' value='" + rs.getDouble("marks") + "'><br>");

                out.println("<button type='submit'>Update</button>");
                out.println("</form>");
            }

        } catch(Exception e){
            e.printStackTrace();
        }
    }
}