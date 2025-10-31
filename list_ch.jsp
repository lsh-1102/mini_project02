<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.*" %>    
<%@page import="check.*" %>    

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script>
function gac(){
	location.href = '<%=request.getContextPath()%>/check_servlet/gac';
}

function list(){
	location.href = '<%=request.getContextPath()%>/check_servlet/list.do';
}

function deletech(job){
	document.form1.job.value = "job";
	location.href = "<%=request.getContextPath()%>/check_servlet/deletech?job="+job;
	
}
</script>
</head>

<body>
<h2>캐릭터 목록</h2>

<button type="button" onclick="gac()">캐릭터 추가</button>
<button type="button" onclick="list()">체크리스트로</button>

<form name="form1" method="post" action="location.href='<%=request.getContextPath()%>/check_servlet/deletech';">
<table border="1">
  <%
  Map chmap=(Map)request.getAttribute("chmap");
  List<CharacterDTO> chitems = (List)chmap.get("chlist");
  for(CharacterDTO chdto : chitems){
  %>
  <tr>
   
   <td><%=chdto.getJob() %></td>
   <td><%=chdto.getOccu() %></td>
   <td><%=chdto.getMain_stat() %></td>
   
   <td>
    <input type="button" value="X" onclick="deletech('<%=chdto.getJob() %>')">
    <input type="hidden" name="job" value="<%=chdto.getJob() %>">
   </td>
   
  </tr>
  <% } %>
</table>
</form>
</body>
</html>