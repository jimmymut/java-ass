<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head><title>Numbers and Sum</title></head>
<body>
    <h2>Enter a Number (n)</h2>
    <form method="post">
        n: <input type="text" name="n"><br><br>
        <input type="submit" value="Show Numbers">
    </form>

    <%
        String nStr = request.getParameter("n");
        if(nStr != null && !nStr.isEmpty()){
            try{
                int n = Integer.parseInt(nStr);
                int sum = 0;
                out.println("<h3>Numbers from 1 to " + n + ":</h3>");
                for(int i = 1; i <= n; i++){
                    out.print(i + " ");
                    sum += i;
                }
                out.println("<h3>Sum = " + sum + "</h3>");
            }catch(Exception e){
                out.println("<p style='color:red;'>Please enter a valid number.</p>");
            }
        }
    %>
</body>
</html>
