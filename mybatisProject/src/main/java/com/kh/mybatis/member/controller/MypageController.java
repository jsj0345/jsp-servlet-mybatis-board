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

/**
 * Servlet implementation class MypageController
 */
@WebServlet("/mypage.me")
public class MypageController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
   
       
    
    public MypageController() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		
		//Member m = (Member)request.getAttribute("loginMember");
		
		if(session.getAttribute("loginMember")==null) { // request는 일회성이니까 session에서 받아와야함.
			
			session.setAttribute("alertMsg", "로그인 후 이용 가능한 서비스입니다.");
			
			response.sendRedirect(request.getContextPath()); // 로그인 조차 안했으면 loginMember가 없음. 
			
			//어차피 수정을 하려는것도 아니고 로그인 됐는지만 보기 위함이니까 m을 샘플로 두고 조건문에 넣은것. 
			
		} else {
			request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request, response);
		}
		
	    /*
	     * 만약에 if문에 response.sendRedirect(request.getContextPath()); 이것만 걸어두면
	     * 어차피 request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request, response);
	     * 이 문장을 만나기에 말이 안된다. 그래서 if~else 구문을 써서 접근을 막아야한다. 
	     * 
	     */
		
	
		// Member m = (Member)request.getAttribute("loginMember");
		
		// request.setAttribute("m",m); 
		
		
		 
		
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		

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

@WebServlet("/mypage.me")
public class MyPageController extends HttpServlet {

  private static final long serialVersionUID = 1L;
	
  public MypageController() {
      super();      
  }
  
  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    
    HttpSession session = request.getSession();
    
    request.getRequestDispatcher("/WEB-INF/views/member/mypage.jsp").forward(request,response); 
      
  }
  
  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
  
  }
  
  
   
     

}
   
   
   
   
*/
