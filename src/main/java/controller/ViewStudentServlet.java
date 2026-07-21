package controller;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewStudents")
public class ViewStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        StudentDAO dao = new StudentDAO();

        ArrayList<Student> list = dao.getAllStudents();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>View Students</title>");
        out.println("</head>");
        out.println("<body>");

        out.println("<h2 align='center'>Student Details</h2>");

        out.println("<table border='1' align='center' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>S.No</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Course</th>");
        out.println("<th>Address</th>");
        out.println("<th>DOB</th>");
        out.println("<th>Update</th>");
        out.println("<th>Delete</th>");
        out.println("</tr>");

        int i = 1;

        for (Student s : list) {

            out.println("<tr>");

            // Continuous serial number
            out.println("<td>" + i++ + "</td>");

            out.println("<td>" + s.getName() + "</td>");
            out.println("<td>" + s.getEmail() + "</td>");
            out.println("<td>" + s.getPhone() + "</td>");
            out.println("<td>" + s.getCourse() + "</td>");
            out.println("<td>" + s.getAddress() + "</td>");
            out.println("<td>" + s.getDateOfBirth() + "</td>");

            out.println("<td><a href='updateStudent?id="
                    + s.getStudentId() + "'>Update</a></td>");

            out.println("<td><a href='deleteStudent?id="
                    + s.getStudentId() + "'>Delete</a></td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><center>");
        out.println("<a href='dashboard.html'>Back to Dashboard</a>");
        out.println("</center>");

        out.println("</body>");
        out.println("</html>");
    }
}