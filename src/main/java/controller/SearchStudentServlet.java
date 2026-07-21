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

@WebServlet("/searchStudent")
public class SearchStudentServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String keyword = request.getParameter("keyword");

        StudentDAO dao = new StudentDAO();

        ArrayList<Student> list = dao.searchStudent(keyword);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html><body>");

        out.println("<h2 align='center'>Search Result</h2>");

        out.println("<table border='1' align='center' cellpadding='10'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Name</th>");
        out.println("<th>Email</th>");
        out.println("<th>Phone</th>");
        out.println("<th>Course</th>");
        out.println("<th>Address</th>");
        out.println("<th>DOB</th>");
        out.println("</tr>");

        for(Student s : list){

            out.println("<tr>");

            out.println("<td>"+s.getStudentId()+"</td>");
            out.println("<td>"+s.getName()+"</td>");
            out.println("<td>"+s.getEmail()+"</td>");
            out.println("<td>"+s.getPhone()+"</td>");
            out.println("<td>"+s.getCourse()+"</td>");
            out.println("<td>"+s.getAddress()+"</td>");
            out.println("<td>"+s.getDateOfBirth()+"</td>");

            out.println("</tr>");

        }

        out.println("</table>");

        out.println("<br><center><a href='dashboard.html'>Dashboard</a></center>");

        out.println("</body></html>");

    }

}