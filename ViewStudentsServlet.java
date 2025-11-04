import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class ViewStudentsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body><h2>Student List</h2>");
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "password");

            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");

            out.println("<table border='1'><tr><th>ID</th><th>Name</th><th>Gender</th><th>Email</th><th>Course</th><th>Reg Date</th></tr>");
            while(rs.next()){
                out.println("<tr><td>"+rs.getInt("id")+"</td><td>"+rs.getString("fullname")+"</td><td>"
                        +rs.getString("gender")+"</td><td>"+rs.getString("email")+"</td><td>"
                        +rs.getString("course")+"</td><td>"+rs.getString("reg_date")+"</td></tr>");
            }
            out.println("</table>");
            con.close();
        } catch(Exception e){
            e.printStackTrace(out);
        }
        out.println("</body></html>");
    }
}
