<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>

<!-- 제이쿼리 문법을 실행해야 하므로 script 추가. -->
<style>
.outer {
		width : 900px;
		background-color: black;
		color : white;
		margin : auto;
		margin-top : 50px;
	}
	
	.login-area{
		text-decoration: none;
		color : black;
		font-size : 12px;
	}
	
	.nav-area{
		background-color: black;
		color : white;
		height : 50px;
	}
	
	.menu{
		width : 250px;
		height : 50px;
		vertical-align : middle;
		font-size : 20px;
		font-weight : bold;
		display : table-cell;
	}
	
	.menu:hover{
		background-color: darkgray;
		cursor : pointer;
	}

</style>

</head>
<body>
	<!-- 알림 메시지가 담겨있다면 -->
	<!-- 이건 리다이렉트되도 메시지를 띄움. 리다이렉트 할때 이 파일로 가는 경우가 있기 때문.  -->
	<c:if test="${not empty alertMsg }">
		<script>
			//메시지 띄우기
			alert("${alertMsg}");
		</script>
		<!-- 더이상 필요없으니 지우기 -->
		<c:remove var="alertMsg" />
	</c:if>

	<!-- 
		MemberLogoutController 만들어서 처리하기 
		get방식으로 요청 
		힌트는 loginMember를 지우기 -> 메인페이지로 재요청
		
	 -->
	<!-- contextPath 가 길어지니 변수처리해서 짧게 쓰기 -->
	<c:set var="contextRoot" value="${pageContext.request.contextPath }" />

	<h1 align="center">Hello Mybatis</h1>

	<div class="login-area" align="right">
		<!-- 로그인 전 화면과 로그인 후 화면 구성하기  -->

		<c:choose>
			<c:when test="${empty loginMember }"> <!-- loginMember라는 변수가 비어있을때. -->
				<form action="${pageContext.request.contextPath}/login.me"
					method="post">
					<!-- 여기서 pageContext.request.contextPath는 매번 
					컨텍스트 루트를 적기도 힘들고 그리고 컨텍스트 루트를 혹시 변경한다고 하더라도
					동적으로 변하게 할 수 있음. (즉, 바껴도 매번 적을 필요가 없다는것!)
					
					 -->
					<%-- 		동적으로 contextRoot 받아오기 	
					<%=request.getContextPath() %> --%>
					
					<!-- 
					 로그인 버튼을 누르면 서블릿 호출.
					 호출 할때 입력한 아이디와 비밀번호는 userId, userPwd에 대한 value값으로 지정됨.
					 그래서 value값을 꺼내오려면 request 객체에서 getParameter 메서드로 꺼내와야함. 
					 -->
					<table>
						<tr>
							<td>아이디</td>
							<td><input type="text" name="userId" required></td>
							<td rowspan="2"><button type="submit">로그인</button></td>
						</tr>
						<tr>
							<td>비밀번호</td>
							<td><input type="password" name="userPwd" required>
							</td>
						</tr>
						<tr>
							<td colspan="3"><a href="${contextRoot}/insert.me">회원가입</a>
								<a>ID/PWD 찾기</a></td>
						</tr>
					</table>
				</form>
			</c:when>
			<c:otherwise>
				<div>
					<table>
						<tr>
							<td colspan="2">
								<h3>${loginMember.userName}님환영합니다.</h3>
							</td>
						</tr>
						<tr>
						    <!-- MypageController 만들어서 mypage.me 매핑 주소 요청 및 연결 후 
						         해당 페이지에 각 요소에 로그인 되어 있는 회원 정보 띄워 주기 
						    -->
						    
						    <!--
						        로그인이 되어있지 않은채로 mypage요청을 한다면
						        로그인 후 이용 가능한 서비스입니다. 라는 메시지를 띄우고 메인페이지로 보내버리기
						        로그인 되어있을경우 마이페이지로 이동.
						    -->
						    
						    <!-- 
						       href니까 doget메소드를 활용해야함. 
						       그리고 웹 서블릿 경로를 지정. 
						     -->
							<td><a href="${contextRoot}/mypage.me">마이페이지</a></td>
							<td><a href="${contextRoot}/logout.me">로그아웃</a></td>
						</tr>
					</table>
				</div>
			</c:otherwise>
		</c:choose>
	</div>

	<br>

	<div class="nav-area" align="center">
		<div class="menu" onclick="location.href='${contextRoot}'">HOME</div>
		<div class="menu">공지사항</div>
		<div class="menu" onclick="location.href='${contextRoot}/list.bo?currentPage=1'">게시판</div>
		<div class="menu">ETC</div>
	</div>




</body>
</html>