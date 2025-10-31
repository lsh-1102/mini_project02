<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.*" %>    
<%@page import="check.*" %>    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>퀘스트 목록</title>
<script>
function gaq(){
	location.href = '<%=request.getContextPath()%>/check_servlet/gaq';
}

function list(){
	location.href = '<%=request.getContextPath()%>/check_servlet/list.do';
}

function deleteq(name){
	document.form1.name.value = "name";
	location.href = "<%=request.getContextPath()%>/check_servlet/deleteq?name="+name;
}

</script>
</head>
<body>

<h2>퀘스트 목록</h2>

<button type="button" onclick="gaq()">퀘스트 추가</button>
<button type="button" onclick="list()">체크리스트로</button>

<form name=form1 method="post">
<table border="1">

  <%
  Map qmap=(Map)request.getAttribute("qmap");
  List<QuestDTO> qitems = (List)qmap.get("qlist");
  for(QuestDTO qdto : qitems){
  %>
  
   <tr>
   
   <td><%=qdto.getType() %></td>
   <td><%=qdto.getName() %></td>

   <td>
    <input type="button" value="삭제" onclick="deleteq('<%=qdto.getName() %>')">
    <input type="hidden" name="name" value="<%=qdto.getName() %>">
   </td>
   
   </tr>
   
  <% } %>
  
</table>
</form>
</body>
</html>