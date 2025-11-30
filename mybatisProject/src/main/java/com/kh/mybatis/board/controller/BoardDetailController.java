package com.kh.mybatis.board.controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.mybatis.board.model.service.BoardService;
import com.kh.mybatis.board.model.vo.Board;

@WebServlet("/detail.bo")
public class BoardDetailController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public BoardDetailController() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		
		//boardListView에서 해당하는 tr행을 클릭했을때 함수를 실행해서 쿼리스트링에 bno=갖고온 번호를 브라우저 url에. 
		//url에서 getParameter 메서드 써서 bno 갖고 오기 
		int bno = Integer.parseInt(request.getParameter("bno"));
		
		//서비스 객체에 대한 참조값을 얻어와서 조회수에 관한 메서드, 게시판 고르는 메서드 호출. 
		BoardService service = new BoardService();
		
		int result = service.increaseCount(bno);
		
		
		if(result > 0) { //조회수 증가 성공 - 해당 게시글 정보 조회하기 (selectBoard)
			Board b = service.selectBoard(bno);
			
			//System.out.println(b);
			
			request.setAttribute("b", b); // JSP 적용 
			
			//조회 성공시 상세보기 페이지로 위임
			request.getRequestDispatcher("/WEB-INF/views/board/boardDetailView.jsp").forward(request, response); 
			
		} else { //에러페이지 또는 에러메시지 보내고 게시글 목록 페이지로 이동시키기
			
			session.setAttribute("alertMsg", "상세조회 실패");
			
			//실패했으니 목록으로 되돌려주기
			//System.out.println(request.getHeader("referer"));
			//response.sendRedirect(request.getHeader("referer"));
			
			String ref = request.getHeader("referer");
			//예를 들어서, 네이버에서 검색을 한다음에 검사로 request header를 보면
			//referer에 관한 정보가 나오는데 이 정보는 이전 페이지를 보여줌. 
			
			if(ref==null) {
				//목록으로 보내기 (이전 주소정보 없을때)
				response.sendRedirect(request.getContextPath()+"/list.bo?currentPage=1");
			} else {
				response.sendRedirect(ref);
			}
			
		}
		
		
		
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}

/*
package com.kh.mybatis.board.controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.mybatis.board.model.service.BoardService;
import com.kh.mybatis.board.model.vo.Board;

@WebServlet("/detail.bo")
public class BoardDetailController extends HttpServlet {

    private static final long serialVersionUID = 1L;
       
   
    public BoardDetailController() {
        super();
        
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       
       int bno = Integer.parseInt(request.getParameter("bno")); // 게시글 번호 받기
       
       BoardService service = new BoardService(); // 해당 번호에 맞는 게시판 갖고오기
       
       int result = service.increaseCount(bno);
       
       HttpSession session = request.getSession();
       
       //조회수를 올릴라면 어떻게 해야 할까 ? 
         
       if(result > 0) {
       
        Board b = service.selectBoard(bno);
        
        request.setAttribute("b",b);
        
        request.getRequestDispatcher("/WEB-INF/views/board/boardDetailView.jsp").forward(request,response);
       } else {  
       
          session.setAttribute("alertMsg","상세조회 실패");
          
          String ref = request.getHeader("referer");
          
          if(ref==null) {
             //목록으로 보내기 (이전 주소정보 없을때)
             response.setRedirect(request.getContextPath()+"/list.bo?currentPage=1");
          } else {
             response.sendRedirect(ref);
          }   
       
       
       
       
       r
       
    }

}
*/
