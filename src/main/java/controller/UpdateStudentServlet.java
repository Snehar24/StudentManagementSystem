package controller;

import java.io.IOException;
import java.io.PrintWriter;

import dao.StudentDAO;
import model.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateStudent")
public class UpdateStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(request.getParameter("id"));

        StudentDAO dao = new StudentDAO();

        Student s = dao.getStudentById(id);

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Update Student</title></head>");
        out.println("<body>");

        out.println("<h2 align='center'>Update Student</h2>");

        out.println("<form action='updateStudent' method='post'>");

        out.println("<input type='hidden' name='id' value='" + s.getStudentId() + "'>");

        out.println("Name:<br>");
        out.println("<input type='text' name='name' value='" + s.getName() + "'><br><br>");

        out.println("Email:<br>");
        out.println("<input type='email' name='email' value='" + s.getEmail() + "'><br><br>");

        out.println("Phone:<br>");
        out.println("<input type='text' name='phone' value='" + s.getPhone() + "'><br><br>");

        out.println("Course:<br>");
        out.println("<input type='text' name='course' value='" + s.getCourse() + "'><br><br>");

        out.println("Address:<br>");
        out.println("<input type='text' name='address' value='" + s.getAddress() + "'><br><br>");

        out.println("DOB:<br>");
        out.println("<input type='date' name='dob' value='" + s.getDateOfBirth() + "'><br><br>");

        out.println("<input type='submit' value='Update Student'>");

        out.println("</form>");

        out.println("</body>");
        out.println("</html>");

    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Student s = new Student();

        s.setStudentId(Integer.parseInt(request.getParameter("id")));
        s.setName(request.getParameter("name"));
        s.setEmail(request.getParameter("email"));
        s.setPhone(request.getParameter("phone"));
        s.setCourse(request.getParameter("course"));
        s.setAddress(request.getParameter("address"));
        s.setDateOfBirth(request.getParameter("dob"));

        StudentDAO dao = new StudentDAO();

        if (dao.updateStudent(s)) {

            response.sendRedirect("viewStudents");

        } else {

            response.getWriter().println("<h2>Update Failed</h2>");

        }

    }

}