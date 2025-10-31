<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<script>
function insertch(){
	document.form1.submit();
}

function glc(){
	location.href = '<%=request.getContextPath()%>/check_servlet/glc';
}
</script>

<body>
<h1>캐릭터 추가</h1>

<form name="form1" method="post" action="<%=request.getContextPath()%>/check_servlet/insertch">

<input type="button" value="추가" onclick="insertch()" >
<button type="button" onclick="glc()">캐릭터 리스트</button>
<br>

직업
<input type="text" name="job" placeholder="직업 입력">
<br>

소속
<select name="occu">
 <option value="전사">전사</option>
 <option value="마법사">마법사</option>
 <option value="궁수">궁수</option>
 <option value="도적">도적</option>
 <option value="해적">해적</option>
</select>
<br>

주스탯
<select name="main_stat">
 <option value="힘">힘</option>
 <option value="덱">덱</option>
 <option value="럭">럭</option>
 <option value="인트">인트</option>
</select>

</form>

</body>
</html>