package servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import service.StudentService;

public class DeleteStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        int id = Integer.parseInt(req.getParameter("id"));

        new StudentService().deleteStudent(id);

        res.sendRedirect("viewStudents");
    }
}