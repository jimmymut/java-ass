import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class SumProductServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int num1 = Integer.parseInt(request.getParameter("num1"));
        int num2 = Integer.parseInt(request.getParameter("num2"));
        int sum = num1 + num2;
        int product = num1 * num2;

        out.println("<html><body>");
        out.println("<h3>Results:</h3>");
        out.println("Sum: " + sum + "<br>");
        out.println("Product: " + product);
        out.println("</body></html>");
    }
}
