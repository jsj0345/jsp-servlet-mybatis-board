package com.kh.mybatis.member.controller;

import java.io.IOException;


import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet("/logout.me")
public class MemberLogoutController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public MemberLogoutController() {
        super();
        
    }

	//href를 통해서 왔으니 get메서드 이용
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		//내가 추가한 부분. 
		HttpSession session = request.getSession(); // 기존에 있던거 갖고오기.
		
		session.removeAttribute("loginMember"); // 세션에 로그인멤버가 있으니 정보를 없애기. 
		
		session.setAttribute("alertMsg", "로그아웃 되었습니다.");
		
		response.sendRedirect(request.getContextPath()); // 메인 페이지로 이동.
		
		/*
		 * session에 로그인 멤버 객체가 저장되어있음.
		 * 그러면 이 객체를 삭제해야함.
		 * 로그아웃을 할 때는 데이터베이스에 있는 데이터를 제거하는게 아니다. (이러면 회원 탈퇴임)
		 * 즉, session에 있는거만 제거하면 데이터베이스에 있는 데이터는 그대로 있음.(회원 정보가 안죽음)
		 * 
		 */
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}

/*
package com.kh.mybatis.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/logout.me")
public class MemberLogoutController extends HttpServlet {
  private static final long serialVersionUID = 1L;
  
  public MemberLogoutController() {
    super();
  }
  
  protected void doGet(HttpServletRequest request, HttpServletResponse response) {
    
      //내가 추가한 부분.
      HttpSession session = request.getSession(); // 기존에 있던거 갖고오기
      
      session.removeAttribute("loginMember"); // 세션에 로그인 멤버가 있으니 제거하기
      
      session.setAttribute("alertMsg", "로그아웃 되었습니다.");
      
      response.sendRedirect(request.getContextPath());
  }    

 
*/ 
