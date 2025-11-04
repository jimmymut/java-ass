import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class NumberServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int n = Integer.parseInt(request.getParameter("n"));
        int sum = 0;

        out.println("<html><body>");
        out.println("<h3>Numbers from 1 to " + n + ":</h3>");
        for(int i = 1; i <= n; i++){
            out.print(i + " ");
            sum += i;
        }
        out.println("<h3>Sum = " + sum + "</h3>");
        out.println("</body></html>");
    }
}
