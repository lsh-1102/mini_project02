<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.*" %>    
<%@page import="check.*" %>    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>1111</title>
  <%
  Map qmap=(Map)request.getAttribute("qmap");
  List<QuestDTO> qitems = (List)qmap.get("qlist");
  %>
<script>
function test(){
	location.href="<%=request.getContextPath()%>/check_servlet/gt2";
}

</script>
</head>
<body>
<button type="button" onclick="test()">테스트</button>


<table border="1">

  <%
  for(QuestDTO qdto : qitems){
  %>
  
   <tr>
   
   <td><%=qdto.getType() %></td>
   <td><%=qdto.getName() %></td>
   
   <td>
   <form name=form1 method="post">
   <input type="hidden" name="name" value="<%=qdto.getName() %>">
   </form>
   </td>
   
   </tr>
   
  <% } %>
  
</table>

</body>
</html>