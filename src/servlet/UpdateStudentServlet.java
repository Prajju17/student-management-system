package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

import service.StudentService;

public class UpdateStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        double marks = Double.parseDouble(req.getParameter("marks"));

        new StudentService().updateStudent(id, name, marks);

        res.sendRedirect("viewStudents");
    }
}