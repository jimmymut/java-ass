import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class RegisterStudentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String fullname = request.getParameter("fullname");
        String gender = request.getParameter("gender");
        String email = request.getParameter("email");
        String course = request.getParameter("course");
        String regDate = request.getParameter("regDate");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "password");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students (fullname, gender, email, course, reg_date) VALUES (?, ?, ?, ?, ?)");
            ps.setString(1, fullname);
            ps.setString(2, gender);
            ps.setString(3, email);
            ps.setString(4, course);
            ps.setString(5, regDate);

            int i = ps.executeUpdate();
            if(i > 0)
                out.println("<h3>Student Registered Successfully!</h3>");
            else
                out.println("<h3>Registration Failed.</h3>");

            con.close();
        } catch(Exception e){
            e.printStackTrace(out);
        }
    }
}
