<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Sum and Product using JSP</title>
</head>
<body>
    <h2>Enter Two Numbers</h2>
    <form method="post">
        Number 1: <input type="text" name="num1"><br><br>
        Number 2: <input type="text" name="num2"><br><br>
        <input type="submit" value="Calculate">
    </form>

    <%
        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        if(n1 != null && n2 != null && !n1.isEmpty() && !n2.isEmpty()){
            try{
                int a = Integer.parseInt(n1);
                int b = Integer.parseInt(n2);
                int sum = a + b;
                int product = a * b;
    %>
                <h3>Results:</h3>
                <p>Sum: <%= sum %></p>
                <p>Product: <%= product %></p>
    <%
            } catch(Exception e){
                out.println("<p style='color:red;'>Please enter valid numbers.</p>");
            }
        }
    %>
</body>
</html><%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Sum and Product using JSP</title>
</head>
<body>
    <h2>Enter Two Numbers</h2>
    <form method="post">
        Number 1: <input type="text" name="num1"><br><br>
        Number 2: <input type="text" name="num2"><br><br>
        <input type="submit" value="Calculate">
    </form>

    <%
        String n1 = request.getParameter("num1");
        String n2 = request.getParameter("num2");
        if(n1 != null && n2 != null && !n1.isEmpty() && !n2.isEmpty()){
            try{
                int a = Integer.parseInt(n1);
                int b = Integer.parseInt(n2);
                int sum = a + b;
                int product = a * b;
    %>
                <h3>Results:</h3>
                <p>Sum: <%= sum %></p>
                <p>Product: <%= product %></p>
    <%
            } catch(Exception e){
                out.println("<p style='color:red;'>Please enter valid numbers.</p>");
            }
        }
    %>
</body>
</html>