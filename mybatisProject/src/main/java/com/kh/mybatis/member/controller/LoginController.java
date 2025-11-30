package com.kh.mybatis.member.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.kh.mybatis.member.model.service.MemberService;
import com.kh.mybatis.member.model.vo.Member;


@WebServlet("/login.me") // form 태그에서 로그인 버튼을 누르는 순간 서블릿 호출. 
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public LoginController() {
        super();
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//form 태그 메서드가 post이므로 doPost에 작성
		
		//get메서드와 다르게 post 메서드는 body부에서 시작함.
		//그러면 UTF-8을 따로 지정 해줘야함. 
		request.setCharacterEncoding("UTF-8");
		
		String userId = request.getParameter("userId");
		String userPwd = request.getParameter("userPwd");
		
		//service에 데이터 전달 및 요청
		//마이바티스 구문은 매개변수 전달이 하나만 가능하기 때문에 데이터가 여러개일 경우 하나의 묶음으로 처리하여 요청하기
		Member m = new Member();
		
		m.setUserId(userId);
		m.setUserPwd(userPwd);
		
		Member loginMember = new MemberService().loginMember(m);
		
		System.out.println(loginMember);
		
		//페이지가 이동되어도 로그인이 풀리지 않고 로그인 정보를 계속 가지고 다닐 수 있도록
		//session에 다 담아주기 HttpSession.
		//session은 모든 jsp 모든 servlet에서 접근 가능한 공유범위
		HttpSession session = request.getSession();
		
		
		
		if(loginMember!=null) { //데이터 베이스에 회원 등록되어 있을때.
			session.setAttribute("loginMember",loginMember);
			session.setAttribute("alertMsg", "로그인 성공!");
		} else { //데이터 베이스에 회원이 없을때. 
			session.setAttribute("alertMsg", "로그인 실패!");
			
		}
		
		//로그인 처리가 되었으니 기존 요청을 마무리하고 메인 페이지로 이동 요청을 보낸다.
		//Redirect : 재요청
		response.sendRedirect(request.getContextPath()); // 컨텍스트루트를 받아와서 메인페이지로 보내기 
		
		
		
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

import com.kh.mybatis.member.model.service.MemberService;
import com.kh.mybatis.member.model.vo.Member;

@WebServlet("/login.me")
public class LoginController extends HttpServlet {
  
  private static final long serialVersionUID = 1L;
  
  public LoginController() {
    super();
  }
  
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	response.getWriter().append("Served at: ").append(request.getContextPath());
  }
  
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException {
     // form 태그 메서드가 post이므로 doPost에 작성
     
     // get메서드와 다르게 post 메서드는 body부에서 시작함.
     // 그러면 UTF-8을 따로 지정 해줘야함.
     request.setCharacterEncoding("UTF-8");
     
     String userId = request.getParameter("userId");
     String userPwd = request.getParameter("userPwd");
     
     //service에 데이터 전달 및 요청
     //마이바티스 구문은 매개변수 전달이 하나만 가능하기 때문에 데이터가 여러개일 경우 하나의 묶음으로 처리
     Member m = new Member(); 
     
     m.setUserId(userId);
     m.setUserPwd(userPwd);
     
     Member loginMember = new MemberService().loginMember(m);
     
     
     
     if(loginMember!=null) {
       session.setAttribute("loginMember",loginMember);
       session.setAttribute("alertMsg","로그인 성공!");
     } else { //데이터 베이스에 회원이 없을때
       session.setAttribute("alertMsg","로그인 실패!");
     }
     
     //로그인 처리가 되었으니 기존 요청을 마무리하고 메인 페이지로 이동 요청을 보낸다.
     //Redirect: 재요청
     response.sendRedirect(request.getContextPath());     
  }
  
*/ 
