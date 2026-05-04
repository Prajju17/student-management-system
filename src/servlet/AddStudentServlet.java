package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

import model.Student;
import service.StudentService;

public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        double marks = Double.parseDouble(req.getParameter("marks"));

        new StudentService().addStudent(new Student(id, name, marks));

        res.getWriter().println("Student Added Successfully");
    }
}