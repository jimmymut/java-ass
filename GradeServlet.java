import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class GradeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int marks = Integer.parseInt(request.getParameter("marks"));
        String grade;
        if(marks >= 80)
            grade = "A";
        else if(marks >= 60)
            grade = "B";
        else if(marks >= 40)
            grade = "C";
        else
            grade = "D";

        out.println("<html><body>");
        out.println("<h3>Your Grade: " + grade + "</h3>");
        out.println("</body></html>");
    }
}
