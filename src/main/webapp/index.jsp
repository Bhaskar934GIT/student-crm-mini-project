<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>login</title>
</head>
<body> 
     <h1>login here</h1>
     <form action="login" method="post">
     Email: <input type="text" name="email"/>
     Password: <input type="password" name="pwd">
     <input type="submit" value="login"/>
     </form>
     <%
        if(request.getAttribute("status") != null){
         out.print(request.getAttribute("status"));
        }
     %>
</body>
</html>