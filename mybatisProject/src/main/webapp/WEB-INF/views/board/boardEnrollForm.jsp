<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	

	<%@ include file="/WEB-INF/views/common/menubar.jsp" %>
	
	<!-- 
	
	   boardListView에서 글작성 버튼을 누르면 현재 페이지로 이동되고
	   현재 페이지에서 등록 버튼을 누르면 글작성이 되도록 처리하기 
	
	   BoardInsertController - doGet/doPost 각각 이용하기  
	   insert.bo
	   작성자 정보는 어떻게 넣을지 생각해보기 게시글등록시 필요한 작성자 정보 == 회원번호 
	   
	   (생각한 것) -> 글작성할때 로그인을 했을때 아이디를 기준으로 하면되겠는데? 
	   
	   로그인을 하고나서 글작성 버튼 눌러지게끔? 
	   
	   로그인멤버 객체를 session에서 꺼내와서 null일때 아닐때를 조건을 걸어둬서 풀어보면 어떨까?
	   
	   
	   
	
	 -->

	<div class="outer" align="center">
		<br>
		<h2>게시글 상세보기</h2>
		
		<table id="detail-area" align="center" border="1">
			<tr>
				<th width="70">제목</th>
				<td width="70"><input type="text"></td>
				
			</tr>
			<tr>
				<th>작성자</th>
				<td></td>
			</tr>
			<tr>
				<th>내용</th>
				<td>
				   <textarea style="resize:none"></textarea>
				</td>
			</tr>
		</table>
		<br>
	</div>	
		<div align="center">
			<button onclick="location.href='${contextPath}/insert.bo'">등록</button>
			<!-- onclick="location.href='${contextRoot}/list.bo?currentPage=${i} -->
		</div>
		
		<br><br>
		<!-- 댓글 목록 -->
		<div id="reply-area">
			<table border="1" align="center">
				<thead>
					<tr>
						<th>댓글 작성</th>
						<td>
							<textarea id="replyContent" rows="3" cols="50" style="resize:none"></textarea>
						</td>
					</tr>
				</thead>
				<tbody>
					<tr>
						<td>작성자</td>
						<td>내용</td>
						<td>작성일</td>
					</tr>
				
										
				</tbody>
			</table>
		</div>
		<br><br>
	
	
	
	
</body>
</html>