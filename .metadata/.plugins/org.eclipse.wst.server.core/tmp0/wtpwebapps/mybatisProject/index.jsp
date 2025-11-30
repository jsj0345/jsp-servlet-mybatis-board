<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
   <!-- 인덱스 페이지가 띄워지면 바로 main.jsp로 위임되도록 설정하기. -->
   <%-- <jsp:forward page="/WEB-INF/views/main.jsp"/> --%>
   <!-- jsp 경로는 무조건 절대 경로로 작성해야함. -->
   
   <jsp:forward page="/WEB-INF/views/main.jsp"/>
   <!-- 
   쉽게 생각하면 index.jsp는 webapp 폴더에있음 근데 main.jsp는 같은 폴더상에 있지 않음. 다른 위치임.
   그래서 /WEB-INF/views/main.jsp를 다 적어줘야함.
   물론, 컨텍스트루트/src/main/webapp는 생략.(이미 디폴트임) 
    -->
</body>
</html>