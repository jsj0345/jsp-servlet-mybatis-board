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
 * Servlet implementation class MemberUpdateController
 */
@WebServlet("/update.me")
public class MemberUpdateController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
   
    public MemberUpdateController() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		
		
		String userId = request.getParameter("userId");
		String userName = request.getParameter("userName");
		String email = request.getParameter("email");
		String birthday = request.getParameter("birthday");
		String gender = request.getParameter("gender");
		String phone = request.getParameter("phone");
		String address = request.getParameter("address");
		
		Member updateMem = new Member(userId,userName,email,birthday,gender,phone,address);
		
		
		MemberService service = new MemberService();
		
		int result = service.updateMember(updateMem);
		
		HttpSession session = request.getSession();
		
		if(result > 0) {
			
			//회원정보 갱신용 조회메소드
			Member loginMember = service.selectMember(userId);
			
			
			//기존 키값에 데이터 덮어쓰기(갱신)
			/*
			 * 만약에 session.setAttribute("loginMember", updatedMem);이 없으면
			 * 어떻게 될까? 
			 * 
			 * mypage.jsp 파일을 보면 loginMember 객체를 기준으로 각 요소들의 값이 나옴.
			 * 근데 이때는 로그인을 했을때 기준이므로 마이페이지 정보 수정을 하고나서의 데이터를 보여줘야 하므로
			 * loginMember를 value 값을 updatedMem으로 바꿔야함!
			 */
			session.setAttribute("loginMember", updateMem);
			
			session.setAttribute("alertMsg", "정보수정완료");
			
			
		} else {
			session.setAttribute("alertMsg","정보수정실패");
		}
		
		
		//회원 정보를 수정하고 나서도 마이페이지로 다시 가기 
		response.sendRedirect(request.getContextPath()+"/mypage.me");
		
		
		
		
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

@WebServlet("/update.me")
public class MemberUpdateController extends HttpServlet {

   private static final long serialVersionUID = 1L;
        
   public MemberUpdateController() {
       super();     
   }
   
   protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException,IOException {
           
   }
   
   protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
       request.getCharacterEncoding("UTF-8");
       
       String userId = request.getParameter("userId");
       String userName = request.getParameter("userName");
       String email = request.getParameter("EMAIL");
       String birthday = request.getParameter("BIRTHDAY");
       String gender = request.getParameter("GENDER");
       String phone = request.getParameter("PHONE");
       String address = request.getParameter("ADDRESS");
       
       Member updatedMember = new Member(userId,userName,email,birthday,gender,phone,address);
       
       int result = new MemberService().updateMember(updatedMember);
       
       HttpSession session = request.getSession(); 
       
       
       
       if(result > 0) {
          Member loginMember = service.selectMember(userId);
         
          session.setAttribute("alertMsg","회원 정보 수정 완료!");
          session.setAttribute("loginMember",updatedMember);
       } else {
          session.setAttribute("alertMsg","회원 정보 수정 실패!");
       }
       
       response.sendRedirect(request.getHeader("Referer")); 
   }
   
   
   

} 
*/








