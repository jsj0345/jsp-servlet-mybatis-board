package com.kh.mybatis.member.model.service;

import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.common.Template;
import com.kh.mybatis.member.model.dao.MemberDao;
import com.kh.mybatis.member.model.vo.Member;

//연결객체 담당 클래스
public class MemberService {
	
	//MemberDao 선언해놓고 사용하기
	private MemberDao dao = new MemberDao();
	
	
	
	//로그인 메소드
	public Member loginMember(Member m) {
		
		//sqlSession 받아오기(Connection 역할)
		SqlSession sqlSession = Template.getSqlSession();
		
		//전달받은 데이터와 생성한 sqlSession을 함께 dao의 메소드에 전달하기
		Member loginMember = dao.loginMember(sqlSession,m);
		
		//select구문은 트랜잭션처리 필요 없으니 자원 반납만하기
		sqlSession.close();
		
		return loginMember;
		
	}


    //회원 가입 메소드
	public int insertMember(Member m) {
		
		//sqlSession과 함께 데이터 전달
		SqlSession sqlSession = Template.getSqlSession();
		
		int result = dao.insertMember(sqlSession,m);
		
		//DML 구문이니까 트랜잭션 처리
		if(result > 0) {
			sqlSession.commit();
		} else {
		    sqlSession.rollback(); 	
		}	
		
		sqlSession.close(); //자원 반납
		
		return result; 
	}
	
	//회원 수정 메소드
	public int updateMember(Member updateMem) {
		SqlSession sqlSession = Template.getSqlSession();
		
		int result = dao.updateMember(sqlSession, updateMem);
		
		//DML 구문이니까 트랜잭션 처리
		if(result > 0) {
			sqlSession.commit(); 
		} else {
			sqlSession.rollback(); 
		}
		
		sqlSession.close();
		
		return result; 
	}


	//회원정보 조회 
	public Member selectMember(String userId) {
		
		//sqlSession 받아오기(Connection 역할)
		SqlSession sqlSession = Template.getSqlSession();
				
		//전달받은 데이터와 생성한 sqlSession을 함께 dao의 메소드에 전달하기
		Member loginMember = dao.selectMember(sqlSession,userId);
				
		//select구문은 트랜잭션처리 필요 없으니 자원 반납만하기
		sqlSession.close();
				
		return loginMember;
		
	}
	
}


/*

public class MemberService {
  
  //MemberDao 선언해놓고 사용하기
  private MemberDao dao = new MemberDao();
  
  //로그인 메소드
  public Member loginMember(Member m) {
  
    //sqlSession 받아오기 (Connection 역할)
    SqlSession sqlSession = Template.getSqlSession();
    
    //전달받은 데이터와 생성한 sqlSession을 함께 dao의 메소드에 전달하기
    Member loginMember = dao.loginMember(sqlSession, m);
    
    //select구문은 트랜잭션 처리할 필요 없으니 자원 반납만하기
    sqlSession.close();
    
    return loginMember;
  }
  
  //회원가입 메소드
  public int insertMember(Member member) {
  
    //sqlSession 받아오기 (Connection 역할)
    SqlSession sqlSession = Template.getSqlSession();
    
    //전달받은 데이터와 생성한 sqlSession을 함께 dao의 메소드에 전달하기
    int result = dao.insertMember(sqlSession, member);
    
    //트랜잭션 처리가 필요합니다.
    if(result > 0) {
       sqlSession.commit();
    } else {
       sqlSession.rollback(); 
    }
    
    sqlSession.close(); 
    
    return result; 
  
  }
  
  //회원수정 메소드
  public int updateMember(Member updatedMember) {
  
     //SqlSession 받아오기
     SqlSession sqlSession = Template.getSqlSession();
     
     int result = dao.updateMember(sqlSession,updatedMember);
  
     if(result > 0) {
        sqlSession.commit();
     } else {
        sqlSession.rollback(): 
     }
     
     sqlSession.close(); 
  
     return result; 
  
  }
 
*/


