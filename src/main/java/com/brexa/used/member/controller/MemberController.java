package com.brexa.used.member.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.brexa.used.chat.service.ChatService;
import com.brexa.used.chat.vo.ChatRoomVO;
import com.brexa.used.comm.Chaebun;
import com.brexa.used.comm.EncryptUtils;
import com.brexa.used.comm.PageHandler;
import com.brexa.used.comm.PasswordUtil;
import com.brexa.used.comm.SearchCondition;
import com.brexa.used.member.service.MemberService;
import com.brexa.used.member.vo.MemberVO;

@Controller
@RequestMapping(value="/member")
public class MemberController {
	@Autowired
	private MemberService mservice;
	@Autowired
	private ChatService cservice;
	
	@RequestMapping(value="/form")
	public String memberForm(HttpSession session, Model model) {
		//회원객체 초기화(세션에 저장된 회원정보가 있으면 저장)
		MemberVO mvo = null;
		if(isValid(session)) {
			mvo = mservice.selectID((String)session.getAttribute("mid"));
		}
		model.addAttribute("mvo", mvo);
		return "/member/form";
	}
	
	//회원가입
	@PostMapping(value="/join")
	public String memberJoin(MemberVO mvo, RedirectAttributes rattr) {
		System.out.println("MemberController memberJoin() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		//비밀번호 암호화
		mvo.setMpw(EncryptUtils.encryptMD5(mvo.getMpw()));
		//채번
		int maxno = mservice.maxno();
		mvo.setMno(Chaebun.getMno(maxno));
		//가입
		int res = mservice.memberJoin(mvo);
		System.out.println("res >> " + res);
		if(res != 1) {
			String msg = "M_JOIN_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/form";
		}
		String msg = "M_JOIN_SUC";
		rattr.addFlashAttribute("msg", msg);
		return "redirect:/";
	}
	
	//아이디 중복확인
	@PostMapping(value="/idchk")
	@ResponseBody //비동기방식 ajax
	public String idCheck(String mid) {
		System.out.println("MemberController idCheck() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		int idchk = mservice.idCheck(mid);
		System.out.println("idchk >> " + idchk);
		return String.valueOf(idchk);
	}
	
	//회원수정
	@PostMapping(value="/up")
	public String memberUpdate(MemberVO mvo, RedirectAttributes rattr) {
		System.out.println("MemberController memberUpdate() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = mservice.memberUpdate(mvo);
		String msg = (res == 1) ? "M_UP_SUC" : "M_UP_ERR";
		rattr.addFlashAttribute("msg", msg);
		return "redirect:/member/form";
	}
	
	// 마이페이지 이동
	@RequestMapping(value="/mypage")
	public String mypage(HttpSession session, RedirectAttributes rattr, Model model) { // ⭐ Model 추가
	    
	    // 1. 로그인 체크 (이미 있는 코드)
	    if(!isValid(session)) {
	        String msg = "NO_LOGIN";
	        rattr.addFlashAttribute("msg", msg);
	        return "redirect:/login";
	    }

	    // 2. 로그인 확인 후 채팅 개수 가져오기 (추가할 코드)
	    try {
	        String mno = (String) session.getAttribute("mno");
	        
	        // 서비스에서 내가 참여 중인 채팅방 목록 가져오기
	        List<ChatRoomVO> cList = cservice.selectChatRoomList(mno);
	        
	        // 안 읽은 메시지 총합 계산
	        int totalUnread = 0;
	        if(cList != null) {
	            for(ChatRoomVO cvo : cList) {
	                totalUnread += cvo.getUnreadCount();
	            }
	        }
	        
	        // JSP로 합계 전달
	        model.addAttribute("totalUnread", totalUnread);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        // 에러 발생 시 0으로 초기화해서 페이지는 열리게 함
	        model.addAttribute("totalUnread", 0);
	    }

	    return "member/mypage";
	}
	
	//회원리스트
	@RequestMapping(value="/list")
	public String memberList(SearchCondition sc, HttpSession session, RedirectAttributes rattr, Model model) {
		System.out.println("MemberController memberList() 함수 진입 =======");
		System.out.println("sc >> " + sc);
		if(!isValid(session)) {
			String msg = "M_LST_LNK_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/login";
		}
		//검색조건에 따른 총 회원 수
		int cnt = mservice.memberCnt(sc);
		//페이징
		PageHandler ph = new PageHandler(cnt, sc);
		List<MemberVO> mList = mservice.memberList(sc);
		System.out.println("mList >> " + mList);
		if(mList == null) {
			String msg = "M_LST_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/member/mypage";
		}
		model.addAttribute("mList", mList);
		model.addAttribute("ph", ph);
		return "/member/list";
	}
	
	//상세조회
	@RequestMapping(value="/one")
	public String memberOne(String mno, RedirectAttributes rattr, Model model) {
		System.out.println("MemberController memberOne() 함수 진입 =======");
		System.out.println("mno >> " + mno);
		if(mno == null || mno == "") {
			String msg = "M_ONE_LNK_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/member/mypage";
		}
		MemberVO mvo = mservice.memberOne(mno);
		System.out.println("mvo >> " + mvo);
		if(mvo == null) {
			String msg = "M_ONE_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/member/list";
		}
		model.addAttribute("mvo", mvo);
		return "/member/one";
	}
	
	//회원삭제
	@PostMapping(value="/del")
	public String memberDelete(@RequestParam String mno, RedirectAttributes rattr) {
		System.out.println("MemberController memberDelete() 함수 진입 =======");
		System.out.println("mno >> " + mno);
		int res = mservice.memberDelete(mno);
		System.out.println("res >> " + res);
		if(res != 1) {
			String msg = "M_DEL_ERR";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/member/mypage";
		}else {
			String msg = "M_DEL_SUC";
			rattr.addFlashAttribute("msg", msg);
			return "redirect:/logout";
		}
	}
	
	//아이디 찾기
	@PostMapping(value="/searchID")
	@ResponseBody
	public String searchID(MemberVO mvo) {
		System.out.println("LoginController searchID() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		String id = mservice.searchID(mvo);
		System.out.println("id >> " + id);
		
		return id;
	}
	
	//비밀번호 찾기
	@PostMapping(value="/searchPW")
	@ResponseBody
	public String searchPW(MemberVO mvo) {
		System.out.println("LoginController searchPW() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		String mid = mservice.searchPW(mvo);
		System.out.println("mid >> " + mid);
		if(!mid.equals(mvo.getMid())) {
			return null;
		}
		//임시비번
		String pw = PasswordUtil.makeTempPassword();
		System.out.println("pw >> " + pw);
		String mpw = EncryptUtils.encryptMD5(pw);
		System.out.println("mpw >> " + mpw);
		mvo.setMpw(mpw);
		
		//디비 저장
		int res = mservice.pwUpdate(mvo);
		System.out.println("res >> " + res);
		if(res != 1) {
			return null;
		}
		
		//사용자에게 임시번호 전달
		return pw;
	}
	
	//세션에 저장된 회원정보 유무
	public boolean isValid(HttpSession session) {
		String mno = (String)session.getAttribute("mno");
		String mid = (String)session.getAttribute("mid");
		String mname = (String)session.getAttribute("mname");
		
		return mno != null && mid != null && mname != null;
	}
}
