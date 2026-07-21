package controller;

import java.io.IOException;
import java.io.PrintWriter;

import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/addStudent")
public class AddStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        // ADD THIS LINE
        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        Student s = new Student();

        s.setName(request.getParameter("name"));
        s.setEmail(request.getParameter("email"));
        s.setPhone(request.getParameter("phone"));
        s.setCourse(request.getParameter("course"));
        s.setAddress(request.getParameter("address"));
        s.setDateOfBirth(request.getParameter("dob"));

        StudentDAO dao = new StudentDAO();

        if (dao.addStudent(s)) {

            out.println("<h2>Student Added Successfully</h2>");
            out.println("<br>");
            out.println("<a href='dashboard.html'>Dashboard</a>");

        } else {

            out.println("<h2>Failed to Add Student</h2>");

        }
    }
}