<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
    <h1>register here...</h1>
    <form action="register" method="post">
      <pre>
        Name:<input type="text" name="name"/>
       Email:<input type="text" name="email"/>
      Mobile:<input type="text" name="mobile"/>
        <input type="submit" value="save"/>
      </pre>
    </form>
    <%      if(request.getAttribute("msg") != null){
        out.print(request.getAttribute("msg"));
    } 
    %>
           
</body>
</html>