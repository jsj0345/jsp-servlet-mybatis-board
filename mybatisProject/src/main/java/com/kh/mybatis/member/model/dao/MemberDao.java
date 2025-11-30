package com.kh.mybatis.member.model.dao;

import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.member.model.vo.Member;

public class MemberDao {
	
	/*
	 * 기존에 하던 방식대로 기본 생성자 구문에서 xml파일을 읽어올 필요 없이
	 * 마이바티스에게 원하는 구문에 해당하는 메소드를 호출하면 된다.
	 * 이때 매퍼(sql구문이 담긴 xml파일)의 이름(namespace)과 해당 구문에 키값(id)를 이용하여 요청한다.
	 * 요청 메소드 : insert, update, delete, selectOne, selectList....
	 * 
	 * */

	//sqlSession을 이용하여 마이바티스에게 명령하기 (메소드 사용)
	public Member loginMember(SqlSession sqlSession, Member m) {
		
		//사용할 매퍼와 매퍼에 있는 sql구문의 id값을 이용하고 수행된 결과를 받는다. 
		Member loginMember = sqlSession.selectOne("memberMapper.loginMember",m);
		
		
		//지금 받아온 멤버 객체는 아이디와 비밀번호만 있으므로
		//이 정보를 토대로 데이터베이스에서 아이디가 일치하는 데이터를 추출해야한다. 
		//그래서 selectOne 구문을 써보자. 
		
		return loginMember; // 서비스에서 요청한 멤버 객체 반환. 
		
		
	}

	public int insertMember(SqlSession sqlSession, Member m) {
		//int result = sqlSession.insert("memberMaper.insertMember",m);
		
		//return result;
		
		return sqlSession.insert("memberMapper.insertMember",m);
	}
	
	public int updateMember(SqlSession sqlSession, Member updateMem) {
		return sqlSession.update("memberMapper.updateMember",updateMem); 
	}

	public Member selectMember(SqlSession sqlSession, String userId) {
		return sqlSession.selectOne("memberMapper.selectMember",userId);
	}

}

/*
package com.kh.mybatis.member.model.dao;

import org.apache.ibatis.session.SqlSession;

import com.kh.mybatis.member.model.vo.Member;

public class MemberDao {
  
   기존에 하던 방식대로 기본 생성자 구문에서 xml 파일을 읽어올 필요가 없음.
   마이바티스에서 원하는 구문에 해당하는 메소드를 호출하면 된다.
   이때 매퍼(sql구문이 담긴 xml파일)의 이름(namespace)과 해당 구문에 키값(id)를 이용하여 요청한다.
   요청 메소드 : insert, update, delete, selectOne, selectList..
   
   //sqlSession을 이용하여 마이바티스에게 명령하기 (메소드 사용)
   public Member loginMember(SqlSession sqlSession, Member member) {
     
     //사용할 매퍼와 매퍼에 있는 sql구문의 id값을 이용하고 수행된 결과를 받는다.
     Member loginMember = sqlSession.selectOne("memberMapper.loginMember",m);
     
     return loginMember;
   }
   
   //sqlSession을 이용하여 마이바티스에게 명령하기 (메소드 사용)
   public int insertMember(SqlSession sqlSession, Member member) {
      int result = sqlSession.insert("memberMapper.insertMember", member);
      
      return result; 
   }
   
   public int updatedMember(SqlSession sqlSession, Member updatedMember) {
      return sqlSession.update("memberMapper.updatedMember",updatedMember);   
   }   
}     
     

*/
     
    
 
