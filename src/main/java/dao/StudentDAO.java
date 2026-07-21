package dao;

import java.sql.*;
import java.util.ArrayList;
import model.Student;

public class StudentDAO {

    // Add Student
    public boolean addStudent(Student s) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO student(name,email,phone,course,address,date_of_birth) VALUES(?,?,?,?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getCourse());
            ps.setString(5, s.getAddress());
            ps.setString(6, s.getDateOfBirth());

            int i = ps.executeUpdate();

            if (i > 0)
                status = true;

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // View Students
    public ArrayList<Student> getAllStudents() {

        ArrayList<Student> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("SELECT * FROM student");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student s = new Student();

                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setCourse(rs.getString("course"));
                s.setAddress(rs.getString("address"));
                s.setDateOfBirth(rs.getString("date_of_birth"));

                list.add(s);
            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }

 // Get Student By ID
    public Student getStudentById(int id) {

        Student s = null;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "select * from student where student_id=?");

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                s = new Student();

                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setCourse(rs.getString("course"));
                s.setAddress(rs.getString("address"));
                s.setDateOfBirth(rs.getString("date_of_birth"));

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return s;

    }


    // Update Student
    public boolean updateStudent(Student s) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            String sql = "update student set name=?,email=?,phone=?,course=?,address=?,date_of_birth=? where student_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, s.getName());
            ps.setString(2, s.getEmail());
            ps.setString(3, s.getPhone());
            ps.setString(4, s.getCourse());
            ps.setString(5, s.getAddress());
            ps.setString(6, s.getDateOfBirth());
            ps.setInt(7, s.getStudentId());

            int i = ps.executeUpdate();

            if (i > 0)
                status = true;

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return status;

    }


    // Delete Student
    public boolean deleteStudent(int id) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "delete from student where student_id=?");

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            if (i > 0)
                status = true;

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return status;

    }


    // Search Student
    public ArrayList<Student> searchStudent(String keyword) {

        ArrayList<Student> list = new ArrayList<>();

        try {

            Connection con = DBConnection.getConnection();

            String sql = "select * from student where name like ? or course like ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Student s = new Student();

                s.setStudentId(rs.getInt("student_id"));
                s.setName(rs.getString("name"));
                s.setEmail(rs.getString("email"));
                s.setPhone(rs.getString("phone"));
                s.setCourse(rs.getString("course"));
                s.setAddress(rs.getString("address"));
                s.setDateOfBirth(rs.getString("date_of_birth"));

                list.add(s);

            }

            con.close();

        } catch (Exception e) {

            e.printStackTrace();

        }

        return list;

    }
}