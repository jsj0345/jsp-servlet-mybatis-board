package com.kh.mybatis.common;

import java.io.IOException;
import java.io.InputStream;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

//마이바티스에게 명령을 내릴때 필요한 sqlSession 객체 준비하기
public class Template {
	
	public static SqlSession getSqlSession() {
		
		//mybatis-config 에서 설정한 db정보를 이용하여 sqlSession 객체를 생성하고 반환받기
		SqlSession sqlSession = null; 
		
		//파일 경로를 찾을땐 컴파일될때의 기준으로 찾아야함. (class 파일 경로를 찾아야함!,컴퓨터는 class파일을 필요로함.) 
		// /는 classes 폴더(컴파일 된 폴더 최상위를 봐야함) 
		
		String resource = "/resources/mybatis-config.xml";
		
		/*
		 * 파일을 배포할때 src/main/webapp/WEB-INF/classes를 기준으로 배포함. 
		 * 그러면 저 classes 파일을 봐야함. 왜냐하면 파일을 배포할때 컴퓨터가 해석할수 있는 class 파일을 봐야하는데 이 파일을 저 경로에서 볼 수 있음.
		 * 따라서 컴퓨터가 해석을 해야하니 저 경로에서 mybatis-config 파일이 어디있는지를 봐야한다. 
		 * classes파일 아래에 resources 파일이 있고 그안에 mybatis 파일이 있으니까
		 * 경로를 위처럼 작성해주면된다. 
		 */
		
		//입력한 config파일 경로로 연결하는 inputStream 얻어오기
		try {
			//입력한 config 파일 경로로 연결하는 inputStream을 얻어오기
			InputStream inputStream = Resources.getResourceAsStream(resource);
			
			//얻어온 inputStream을 이용하여 SqlSessionFactory 생성하기
			SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
			
			//SqlSessionFactory에서 사용할 SqlSession 객체 받아오기
			//openSession(true/false) : autoCommit 설정 - false면 해제
			sqlSession = sqlSessionFactory.openSession(false);
			
			
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		
		
		return sqlSession;
		
	}

}

/*
package com.kh.mybatis.common;

import java.io.IOException;
import java.io.InputStream;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

//MyBatis에게 명령을 내릴때 필요한 sqlSession 객체 준비하기. 
public class Template{

   public static SqlSession getSqlSession {
       
       //mybatis-config에서 설정한 db정보를 이용하여 sqlSession 객체를 생성하고 반환받기.
       SqlSession sqlSession = null;
       
       //파일 경로를 찾을땐 컴파일될때의 기준으로 찾아야함. (class 파일 경로를 찾아야함!, 컴퓨터는 class 파일을 필요로함)
       String resource = "/resources/mybatis-config.xml"; 
       
       //입력한 config파일 경로로 연결하는 inputStream 얻어오기
       try {
             //입력한 config 파일 경로로 연결하는 inputStream을 얻어오기
             InputStream inputStream = Resources.getResourceAsStream(resource);
             
             //얻어온 inputStream을 이용하여 SqlSessionFactory 생성하기
             SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
             
             //SqlSessionFactory에서 사용할 SqlSession 객체 받아오기
             //openSession(true/false) : autoCommit 설정 - false면 해제
             SqlSession = sqlSessionFactory.openSession(false);
       } catch(IOException e) {
           e.printStackTrace();
        }
             

*/
   

