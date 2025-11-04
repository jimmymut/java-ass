<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Grade Calculator</title>
</head>
<body>
    <h2>Enter Marks (out of 100)</h2>
    <form method="post">
        Marks: <input type="text" name="marks"><br><br>
        <input type="submit" value="Check Grade">
    </form>

    <%
        String marksStr = request.getParameter("marks");
        if(marksStr != null && !marksStr.isEmpty()){
            try{
                int marks = Integer.parseInt(marksStr);
                String grade;
                if(marks >= 80)
                    grade = "A";
                else if(marks >= 60)
                    grade = "B";
                else if(marks >= 40)
                    grade = "C";
                else
                    grade = "D";
    %>
                <h3>Your Grade: <%= grade %></h3>
    <%
            } catch(Exception e){
                out.println("<p style='color:red;'>Please enter a valid number.</p>");
            }
        }
    %>
</body>
</html>
