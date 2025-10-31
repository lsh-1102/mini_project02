<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.*" %>    
<%@page import="check.*" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<script>
function insertq(){
	document.form1.submit();
}
function glq(){
	location.href = '<%=request.getContextPath()%>/check_servlet/glq';
}
</script>
<body>
<h1>퀘스트 추가</h1>

<form name="form1" method="post" action="<%=request.getContextPath()%>/check_servlet/insertq">

<input type="button" value="추가" onclick="insertq()" >
<button type="button" onclick="glq()">퀘스트 리스트</button>
<br>


퀘스트 종류
<select name="type">
 <option value="주간">주간</option>
 <option value="일간">일간</option>
</select>
 <br>
 
퀘스트명
<input type="text" name="name" placeholder="퀘스트명 입력">


<br>

해당 캐릭터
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