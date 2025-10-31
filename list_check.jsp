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
function gt1(checkboxId){
	var checkbox = document.getElementById(checkboxId);
	if(checkbox){
		checkbox.checked = true;
	}else{
		alert("없음");
	}
}
function gt2(checkboxId){
	var checkbox = document.getElementById(checkboxId);
	if(checkbox){
		checkbox.checked = false;
	}else{
		alert("없음");
	}
	
}
function gt3(){
	
}
function gt4(){
	
}

/* 캐릭터 리스트 이동 */
function glc(){
	location.href = "<%=request.getContextPath()%>/check_servlet/glc";
}

/* 퀘스트 리스트 이동 */
function glq(){
	location.href = "<%=request.getContextPath()%>/check_servlet/glq";
}

/* 리스트 보기 설정 */
function changevo(){
	location.href = "<%=request.getContextPath()%>/check_servlet/changevo";
}




</script>

</head>
<body>
<%
int vo = (int) request.getAttribute("vo"); 
int dcount = (int) request.getAttribute("dcount"); 
int wcount = (int) request.getAttribute("wcount"); 

%>


<h1>체크리스트</h1>
<button type="button" onclick="glc()">캐릭터 리스트</button>
<button type="button" onclick="glq()">퀘스트 리스트</button>

<button type="button" onclick="gt1('vo')">테스트1</button>
<button type="button" onclick="gt2('vo')">테스트2</button>
<button type="button" onclick="gt3()">테스트3</button>
<button type="button" onclick="gt4()">테스트4</button>
<br>


<form name="form1" method="post" action="location.href = '<%=request.getContextPath()%>/check_servlet/gt?name'=name;">
<table border="1">


<!-- 첫쨰줄 -->
 <tr>
  <td>필터</td>
  <td colspan="<%=dcount %>">일간</td>
  <td colspan="<%=wcount %>">주간</td>
 </tr>
 
 <!-- 둘째줄 이하 -->
 <tr>
  <td>
  <%
  if(vo == 0) { 
  %>
  <input type="button" value="체크만 보기" onclick="changevo()">
  <%
  }else { 
  %>
  <input type="button" value="전부 보기" onclick="changevo()">
  <%} %>
  </td>

  <%
  Map qmap=(Map)request.getAttribute("qmap");
  List<QuestDTO> qitems = (List)qmap.get("qlist");
  for(QuestDTO qdto : qitems){
  %>
   <td><%=qdto.getName() %></td>
   
    
  <% } %>

 </tr>

	<!-- 셋째줄 이하 -->
  <%
  Map chmap=(Map)request.getAttribute("chmap");
  List<CharacterDTO> chitems = (List)chmap.get("chlist");
  for(CharacterDTO chdto : chitems){
  %>
  <tr>
   <td><%=chdto.getJob() %><input type="checkbox" id="vo" name="vo" value="<%=chdto.getJob() %>"></td>
   
   
   <%
   for(QuestDTO qdto : qitems){  
   %>
    <td>
     <input type="checkbox">
    </td>
   <% } %>
   
  </tr>
  <% } %>

</table>
</form>
</body>
</html>