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
    <h1>update here...</h1>
    <form action="updateReq" method="post">
      <pre>
      name:<input type="text" name="name"  value="<%=request.getAttribute("name")%>"/>
       Email:<input type="text" name="email"  value="<%=request.getAttribute("email")%>"/>
      Mobile:<input type="text" name="mobile" value="<%=request.getAttribute("mobile")%>"/>
        <input type="submit" value="update"/>
      </pre>
    </form>
    <%      if(request.getAttribute("msg") != null){
        out.print(request.getAttribute("msg"));
    } 
    %>
           
</body>
</html>