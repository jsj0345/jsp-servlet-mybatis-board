package com.kh.mybatis.board.controller;

import java.io.IOException;

import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.mybatis.board.model.service.BoardService;
import com.kh.mybatis.board.model.vo.Board;
import com.kh.mybatis.common.model.vo.PageInfo;


@WebServlet("/list.bo")
public class BoardListController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public BoardListController() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//현재 페이지 수 (위치)
		//currentPage는 아래 페이징 바에서 현재 몇 페이지에 속하는지를 나타냄.
		int currentPage = Integer.parseInt(request.getParameter("currentPage"));
		
		//가지고 있는 총 게시글 개수
		//board-mapper(boardMapper) / alias = Board
		int listCount = new BoardService().listCount();
		
		//한 페이지에서 보여질 개수 (5개로 지정) 
		int boardLimit = 5;
		
		
		//페이징바를 몇개까지 보여줄지 개수
		//아래 페이징바를 몇개씩 끊어서 보여줄지를 말하는 것. 
		int pageLimit = 10; 
		
		//계산 처리시 보여질 끝 페이지 수 (endPage보다 작을 수 있음)
		int maxPage = 0;
		// 예를 들어서, 페이징바 1개당 볼수있는 게시글 개수가 5개라고 가정..
		// 근데 글을 45개 올렸다치면 45개의글은 페이징바 9개 까지 필요 (그럼 이게 maxPage) 
		// 페이징바 리미트를 10개까지 걸어뒀으면 10번째는 필요가없음.
		// 그래서 maxPage로 최대 페이징바 어디까지 나타낼지 파악해야함.
		// 게시글 개수에 따른 최대 페이지를 어디까지 나타내냐? 
        //마지막 페이지
		
		/*
		 * maxPage는 listCount와 boardLimit의 영향을 받는 수 
		 * 
		 * 총개수 / 보여질 개수 
		 * 
		 * 14 / 5 -> 두페이지는 꽉 채우고 한페이지는 4개가나옴. 무조건 올림 처리해야함 페이지수는 3개가 되야함.
		 * 
		 * listCount/boardLimit 를 double 계산 처리 후 올림 처리 (ceil)
		 * 
		 * 좀 더 쉽게 말하면 게시글 개수에 따른 최대 페이징 바 
		 * 
		 */
		
		maxPage =(int) Math.ceil((double)listCount/boardLimit);
		
		
		//페이징 처리시 보여질 시작 페이지 수
		int startPage = 0;
		/*
		 * 
		 * startPage는 currentPage와 pageLimit에 영향을 받는 수
		 * pageLimit = 10 인 경우 
		 * 
		 * currentPage는 아래 페이징 바에서 현재 몇 페이지에 속하는지를 나타냄. 
		 * 
		 * currentPage가 1 ~ 10까지일땐 startPage는 1 
		 * currentPage가 11 ~20까지일땐 startPage는 11
		 * currenrPage가 21~30까지일땐 startPage는 21
		 * 
		 * 여기서 말하는 1~10, 11~20, 21~30 페이징바를 의미. 
		 * 1 2 3 4 5 6 7 8 9 10
		 * 
		 * 이렇게 있으면 게시글이 7번째면 2번째 페이징바에 있을거임 이게 currentPage 
		 * 
		 * 
		 * 
		 * 
		 */
		
		startPage = (currentPage-1)/pageLimit * pageLimit + 1; 
		//(currentPage-1), pageLimit는 서로 int형이니까 나눗셈을 하면 소수점 없어짐. 
		
		//페이징 처리시 보여질 끝 페이지 수
		/*
		 * endPage 는 startPage와 pageLimit에 영향을 받는 수
		 * 
		 * 
		 * 
		 */
		int endPage = startPage+pageLimit-1; // 페이징 바를 10개씩 표현되게 한다는 가정하에 55개까지 있으면 endpage는 55개가 있다 하더라도 60임.
		//페이징바에서 무조건 끝 페이징 바 값을 의미함.
		//그럼 당연히 maxPage와는 다른 개념
		
		//생각을 해보면 endPage는 어떻게든 10개가 다 표현됨.
		//그런데 maxPage는 게시글 개수에 따른 나타낼수 있는 최대 페이지수. 
		
		//최대페이지(maxPage)가 endPage수보다 작을때 endPage를 maxPage수로 변경하기
		if(maxPage < endPage) {
			endPage = maxPage; // maxPage에 있는 값을 endPage에 대입하기
		}
		
		//페이징처리에 필요한 값들을 담아 전달할 수 있는 객체 준비하기
		PageInfo pi = new PageInfo(listCount, currentPage, pageLimit, boardLimit, maxPage, startPage, endPage);
	
		//게시글 목록 조회
		ArrayList<Board> list = new BoardService().selectList(pi);
		
		//System.out.println(pi);
		//System.out.println(list);
		
		
		//뷰페이지로 위임할때 목록 정보와 페이징요소 전달하기 
		request.setAttribute("list", list);
		request.setAttribute("pi",pi);
		
		
		request.getRequestDispatcher("/WEB-INF/views/board/boardListView.jsp").forward(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}

/*
package com.kh.mybatis.board.controller;

import java.io.IOException;

import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.kh.mybatis.board.model.service.BoardService;
import com.kh.mybatis.board.model.vo.Board;
import com.kh.mybatis.common.model.vo.PageInfo;

@WebServlet("/list.bo")
public class BoardListController extends HttpServlet {

  private static final long serialVersionUID = 1L;
         
  public BoardListController() {
      super();
  }
  
  protected void doPost(HttpServletRequest request, HttpServletResponse) throws IOException, ServletException {
  
      
  
  }
  
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
     
     //현재 페이지 수 (위치)
     int currentPage = Integer.parseInt(request.getParameter("currentPage"));
     
     //가지고 있는 총 게시글 수 
     //board-mapper(boardMapper) / alias = Board
     int listCount = new BoardService().listCount();
     
     //한 페이지에서 보여질 개수 (5개로 지정)
     int boardLimit = 5;
     
     //페이징바를 몇개까지 보여줄지 개수
     int pageLimit = 10;
     
     //계산 처리시 보여질 끝 페이지 수 (endPage보다 작을 수 있음)
     int maxPage = 0;
     // 예를 들어서, 페이징바 1개당 볼수 있는 게시글 수가 5개라고 가정..
     // 근데 글을 45개 올렸다치면 45개의 글은 페이징바 9개 까지 필요. (그럼 이게 maxPage)
     // 페이징바 리미트를 10개까지 걸어뒀으면 10번째는 필요가없음.
     // 그래서 maxPage로 최대 페이징바 어디까지 나타낼지 파악해야함.
     // 게시글 개수에 따른 최대 페이지를 어디까지 나타내야하나? 
      
      * maxPage는 boardLimit의 영향을 받는 수
      * 
      * 총 개수 / 보여질 개수
      * 
      * 14 / 5 -> 두페이지는 꽉 채우고 한 페이지는 4개가 나옴. 무조건 올림 처리해야함. 페이지 수는 3개가 되어야하ㅁ. 
      * 
      * listCount / boardLimit 를 double 계산 처리 후 올림 처리 (ceil)
      *     
      *     

      maxPage = (int) Math.ceil((double)listCount/boardLimit);
      
      //페이징 처리시 보여질 시작 페이지 수 
      int startPage = 0;
      
      startPage는 currentPage와 pageLimit에 영향을 받는 수
      pageLimit = 10 인 경우
      
      currentPage는 아래 페이징 바에서 현재 몇 페이지에 속하는지를 나타냄.
      
      currentPage가 1~10까지일땐 startPage는 1
      currentPage가 11~20까지일땐 startPage는 11
      currentPage가 21~30까지일땐 startPage는 21
      
      여기서 말하는 1~10, 11~20, 21~30은 페이징바를 의미.
      
      이렇게 있으면 게시글이 7번째면 2번째 페이징바에 있을거임 이게 currentPage.
      
      startPage = (currentPage - 1) / pageLimit * pageLimit + 1;
      //(currentPage-1), pageLimit는 서로 int형이니까 나눗셈을 하면 소수점 없어짐.
       * 
       * endPage는 startPage와 pageLimit에 영향을 받는 수   
       * 
       * 
       
       int endPage = startPage + pageLimit - 1;
       
       //최대페이지(maxPage)가 endPage수 보다 작을 때
       if(maxPage < endPage) {
           endPage = maxPage; // maxPage에 있는 값을 endPage에 대입. 
       }
       
       //페이징처리에 필요한 값들을 담아 전달할 수 있는 객체 준비하기
       PageInfo pi = new PageInfo(listCount, currentPage, pageLimit, maxPage, startPage, endPage);
       
       //게시글 목록 조회
       ArrayList<Board> list = new BoardService().selectList(pi);
       
       //뷰페이지로 위임할때 목록 정보와 페이징 요소 전달하기
       request.setAttribute("list",list);
       request.setAttribute("pi",pi); 
       
       request.getRequestDispatcher("/WEB-INF/views/board/boardListView.jsp").forward(request,response);
       
       
       
       
  }
     

}
  
*/ 


