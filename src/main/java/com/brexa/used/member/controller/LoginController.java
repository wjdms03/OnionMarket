package com.brexa.used.member.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.brexa.used.comm.EncryptUtils;
import com.brexa.used.comm.PasswordUtil;
import com.brexa.used.member.service.MemberService;
import com.brexa.used.member.vo.MemberVO;

@Controller
public class LoginController {

	@Autowired
	private MemberService mservice;
	
	@GetMapping(value="/login")
	public String loginForm() {
		return "/member/logForm";
	}
	
	//로그아웃
	@RequestMapping(value="/logout")
	public String logout(HttpSession session, Model model, RedirectAttributes rattr) {
		//세션 종료
		session.invalidate();
		
		if(model.containsAttribute("msg")) {
			String msg = (String)model.asMap().get("msg");
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/";
		}
		return "redirect:/";
	}
	
	//로그인
	@PostMapping(value="/login")
	public String login(@RequestParam String mid, String mpw, RedirectAttributes rattr, HttpServletRequest request) {
		System.out.println("LoginController login() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		System.out.println("mpw >> " + mpw);
		
		//회원정보 가져오기
		MemberVO mvo = mservice.selectID(mid);
		
		//회원 존재 / 정지회원 확인
		if(mvo != null && "S".equals(mvo.getMdeleteyn())) {
			String msg = "BAN_MEMBER";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/login";
		}
		
		//불일치
		if(!loginCheck(mid, mpw)) {
			String msg = "LOGIN_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/login";
		}
		
		//로그인
		//새션 가져오기
		HttpSession session = request.getSession();
		//새션에 저장
		session.setAttribute("mno", mvo.getMno());
		session.setAttribute("mid", mvo.getMid());
		session.setAttribute("mname", mvo.getMname());
		String msg = "LOGIN_SUC";
		rattr.addFlashAttribute("msg", msg);
		
		return "redirect:/";
	}
	
	@PostMapping(value="/pwConfirm")
	@ResponseBody
	public String pwConfirm(String mid, String mpw) {
		return String.valueOf(loginCheck(mid, mpw));
	}
	
	//아이디 비번 일치 확인
	private boolean loginCheck(String mid, String mpw) {
		System.out.println("LoginController loginCheck() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		System.out.println("mpw >> " + mpw);
		
		//아이디 확인
		MemberVO mvo = mservice.selectID(mid);
		System.out.println("mvo >> " + mvo);
		
		return mvo != null && mvo.getMpw().equals(EncryptUtils.encryptMD5(mpw));
	}
}
