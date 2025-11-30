package com.kh.mybatis.board.model.service;

import java.util.ArrayList;


import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.board.model.dao.BoardDao;
import com.kh.mybatis.board.model.vo.Board;
import com.kh.mybatis.common.Template;
import com.kh.mybatis.common.model.vo.PageInfo;

public class BoardService {
	
	private BoardDao dao = new BoardDao();
	
	public int listCount() {
		
		//SqlSession 받아오기
		SqlSession sqlSession = Template.getSqlSession();
		
		int listCount = dao.listCount(sqlSession);
		
		sqlSession.close();
		
		return listCount;
		
	}

	public ArrayList<Board> selectList(PageInfo pi) {
		
		SqlSession sqlSession = Template.getSqlSession();
		
		ArrayList<Board> list = dao.selectList(sqlSession,pi);
		
		sqlSession.close();
		
		return list;
	}

	public Board selectBoard(int bno) {
		SqlSession sqlSession = Template.getSqlSession();
		
		Board board = dao.selectBoard(sqlSession,bno);
		
		sqlSession.close();
		
		return board; 
	}

	public int increaseCount(int bno) {
		SqlSession sqlSession = Template.getSqlSession();
		
		int result = dao.increaseCount(sqlSession,bno);
		
		//UPDATE 구문
		if(result > 0) {
			sqlSession.commit();
		} else {
			sqlSession.rollback();
		}
		
		sqlSession.close();
		
		return result;
	}

}


/*
package com.kh.mybatis.board.model.service;

import java.util.ArrayList;

import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.board.model.dao.BoardDao;
import com.kh.mybatis.board.model.vo.Board;
import com.kh.mybatis.common.Template;
import com.kh.mybatis.common.model.vo.PageInfo;

public class BoardService {
  
  private BoardDao dao = new BoardDao();
  
  public int listcount() {
    
    SqlSession sqlSession = Template.getSqlSession();
    
    int listCount = dao.listCount(sqlSession);
    
    sqlSession.close();
    
    return listCount;
  }  
   
  public ArrayList<Board> selectList(PageInfo pi) {
  
    SqlSession sqlSession = Template.getSqlSession();
    
    ArrayList<Board> list = dao.selectList(sqlSession,pi);
    
    sqlSession.close();
    
    return list; 
   
  }
  
  public Board selectBoard(int bno) {
    
    SqlSession sqlSession = Template.getSqlSession();
    
    Board board = dao.selectBoard(sqlSession, bno);
    
    sqlSession.close();
    
    return board; 
   
  }
  
  public int increaseNumber(int bno) {
      SqlSession sqlSession = Template.getSqlSession();
      
      int result = dao.increaseNumber(sqlSession, bno);
      
      if(result > 0) {
         sqlSession.commit();
      } else {
         sqlSession.rollback();
      }
      
      sqlSession.close();
      
      return result; 
  
  }
  
  

}
 
*/