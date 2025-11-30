package com.kh.mybatis.board.model.dao;

import java.util.ArrayList;

import org.apache.ibatis.session.RowBounds;
import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.board.model.vo.Board;
import com.kh.mybatis.common.model.vo.PageInfo;

/*
 * BOARD_NO는 단순히 글을 생성할때 매겨지는 고유번호이다.
 * 
 * 예를 들어서 내가 30번째 글을 작성하면 30번 고유번호가 생긴다.
 * 
 * 30개의 글중에서 다섯개를 삭제했다고 가정하자.
 * 
 * 그럼 저글은 정확하게 30번째의 글이 아니다.
 * 
 * 근데 만약에 5개의 글이 삭제된 상황에서 7~10번째의 글을 조회하라고 해보자
 * 
 * 가능한가? 불가능하다. 페이징은 몇번째행부터 몇번째행 이렇게 끊어야하는데 
 * 
 * BOARD_NO로 게시글 올린 순서대로 나열할수야 있지만(몇번째 글인지 파악은 불가) 몇번째 구간부터 몇번째 구간까지 끊을순 없어서
 * 
 * ROWNUM 개념을 쓴다. 
 * 
 * 1 11 23 45 70 이렇게 순서대로 정렬은 가능하다. 근데 23이 3번째인걸 알수있나? 불가능! ROWNUM을 이용하자. 
 * 
 * 
 */


public class BoardDao {

	public int listCount(SqlSession sqlSession) {
		int listCount = sqlSession.selectOne("boardMapper.listCount"); 
		
		//sqlSession에게 board-Mapper에 있는 listCount를 호출  어차피 게시글 개수만 꺼내오면 되므로 selectOne.
		
		return listCount; 
	}

	//게시글 목록 조회 rownum 이용하여 직접 처리 하는 방법 
////	public ArrayList<Board> selectList(SqlSession sqlSession, PageInfo pi) {
//		//페이징 처리 조회 방법
//		//1)직접 게시글 몇번부터 보여줄것인지 지정하는 방법
//		//현재 페이지에 따라서 보여줘야하는 게시글 번호가 다르기 때문에 계산처리 해야함
//		//currentPage = 1 / 게시글은 1~5번 boardLimit = 5 currentPage -> 현재페이지
//		//currentPage = 2 / 게시글은 6~10번 boardLimit = 5
//		//currentPage = 3 / 게시글은 11~15번 boardLimit = 5 끝 게시글은 currentPage * boardLimit
             /*
              * 이거 잘 생각해보자. 혼동 되서 다시 적는다.
              * 
              * BoardListController 클래스를 다시 보자. 
              * startPage = (currentPage-1)/pageLimit * pageLimit + 1;
              * 
              * 이거는 페이징 바에서 맨 처음 페이지를 몇 페이지로 하느냐를 보는 코드다.
              * 
              * 그런데 이제 int start = (pi.getCurrentPage()-1) * pi.getBoardLimit() + 1;
              * 
              * 위 코드 같은 경우에는 그 페이지에서 시작하는 게시판 번호이다. 이걸 절대 헷갈리면 안된다.
              * 
              * 다소 헷갈리니 주의하도록 하자. 
              */
//	
//		
////		HashMap<String, Integer> bno = new HashMap<>(); 
////		
////		//시작번호
////		int start = (pi.getCurrentPage()-1) * pi.getBoardLimit() + 1;
//	
//          여기서 pi로 getCurrentPage() 즉, 현재 페이지를 갖고 오는데
//          이거는 단순히 쿼리스트링에 있는 현재 페이지를 갖고오는것이다.
//          그럼 결론은 버튼을 누르는순간 쿼리스트링으로 현재 페이지 값을 담고 그 값을
//          getParameter로 꺼내온다. 이 원리다. 
////		
////		//끝번호
////		int end = pi.getCurrentPage()*pi.getBoardLimit(); 
////		
////		bno.put("start", start);
////		bno.put("end", end);
//		
//		
//		//2)마이바티스에서 제공하는 객체 rowBounds 이용하기
//		
//		
//		
////		return (ArrayList) sqlSession.selectList("boardMapper.selectList", bno);
////	}
	
	public ArrayList<Board> selectList(SqlSession sqlSession, PageInfo pi) {
		
		//방법2) 마이바티스에서 제공하는 rowbounds 객체 이용하기
		//RowBounds 객체에 매개변수 offset과 limit를 전달한다.
		//offset : 몇개씩 건너뛰고 보여줄것인지에 대한 값
		//limit : 몇개씩 보여줄것인지에 대한 값 - boardLimit 과 같은 값
		
		//한 페이지에 5개씩 게시글을 보여주기
		//1페이지 : 1 ~ 5 / 건너뛸값 없으니 0
		//2페이지 : 6 ~ 10 / 6번부터 보여줘야하니 건너뛸값 5
		//3페이지 : 11 ~ 15 / 11번부터 보여줘야하니 건너뛸값 10
		
		int limit = pi.getBoardLimit();
		int offset = (pi.getCurrentPage()-1)*limit; //현재 페이지가 2페이지면 당연히 한페이지 건너뛰어야함.
		//2페이지면 2-1 * 5 건너뛸값 5니까 맞음. 
		
		RowBounds rowBounds = new RowBounds(offset,limit);
		
		
		// 전달할 파라미터가 없어도 메소드의 매개변수 위치가 정해져있기 때문에 형식을 유지하기 위해 null을 전달한다.
		ArrayList<Board> list = (ArrayList)sqlSession.selectList("boardMapper.selectList",null,rowBounds);
		
		return list; 
	}
	
	//게시글 상세조회
	public Board selectBoard(SqlSession sqlSession,int bno) {
		
		Board board = sqlSession.selectOne("boardMapper.selectBoard",bno);
		
		return board; 
		
	}

	//조회수 증가
	public int increaseCount(SqlSession sqlSession, int bno) {
		return sqlSession.update("boardMapper.increaseCount",bno);
	}
	
}

/*
package com.kh.mybatis.board.model.dao;

import java.util.ArrayList;

import org.apache.ibatis.session.RowBounds;
import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.board.model.vo.Board;
import com.kh.mybatis.common.model.vo.PageInfo;

public class BoardDao{

  public int listCount(SqlSession sqlSession) {
     
     int listCount = sqlSession.selectOne("boardMapper.listCount");
     
     return listCount; 
  
  }

  public ArrayList<Board> selectList(SqlSession sqlSession, PageInfo pi) {
     페이징 처리 조회 방법
     
     1) 직접 게시글 몇번부터 보여줄것인지 지정하는 방법
     
     현재 페이지에 따라서 보여줘야 하는 게시글 번호가 다르기 때문에 계산처리 해야함
     
     currentPage = 1 / 게시글은 1~5번 boardLimit = 5 currentPage -> 현재 페이지
     currentPage = 2 / 게시글은 6~10번 boardLimit = 5
     currentPage = 3 / 게시글은 11~15번 boardLimit = 5 끝 게시글은 currentPage * boardLimit
     
     HashMap<String, Integer> bno = new HashMap<>();
     
     //시작번호
     int start = (pi.getCurrentPage()-1) * pi.getBoardLimit() + 1;
     
     //끝번호 
     int end = pi.getCurrentPage() * pi.getBoardLimit();
     
     bno.put("start",start);
     bno.put("end",end); 
     
     ArrayList<Board> list = sqlSession.selectList("boardMapper.selectList", bno);
     
     return list; 
     
  }
  
  public Board selectBoard(SqlSession sqlSession, int bno) {
      
     return sqlSession.selectOne("boardMapper.boardSelect", bno);  
  }


}
*/

