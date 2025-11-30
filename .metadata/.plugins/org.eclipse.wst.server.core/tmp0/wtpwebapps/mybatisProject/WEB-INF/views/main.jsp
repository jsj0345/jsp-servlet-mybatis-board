<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
  
   <!-- 메뉴바 불러오기 -->
   
   <%@include file="common/menubar.jsp"%>
   
   <%--  <%@는 상대경로 방식 --%>
   
   <%-- <jsp:include>는 절대경로 방식  --%>
   
   <!-- 
   여기서 main.jsp파일은 views 파일 안에 있음. 
   그리고 menubar.jsp도 views안에 있긴 하지만 views보다 더 하위 파일인 common에있음.
   즉, 상대경로로 보면 views까진 같으니까 적을 필요가 업슨거임.
   그래서 common/menubar.jsp까지 적는거임. 
   
    -->


</body>

<script> <!--이따 주석 처리 해야함.  -->
   
   $(function(){
	   
	   /*
	    (참고 자료)
	   	$("#btn2").click(function(){
            console.log($("option:selected"));
            //span에 선택한 요소에 텍스트가 나올 수 있도록 하기
            $("#result").html($("option:selected").html());
        });
	   
	   */
	   
	   $(".list-area>tbody tr").click(function(){
		   
		   let el = $(this).children().first()
		   
		   return el; 
		   
		   
		   
		   
	   });
	   
   });

</script>
</html>