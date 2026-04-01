package com.brexa.used.member.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.brexa.used.comm.SearchCondition;
import com.brexa.used.member.dao.MemberDAO;
import com.brexa.used.member.vo.MemberVO;

@Service
public class MemberServiceImpl implements MemberService{
	@Autowired
	private MemberDAO mdao;
	
	//회원가입
	@Override
	public int memberJoin(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberService memberJoin() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = mdao.memberJoin(mvo);
		System.out.println("res >> " + res);
		return res;
	}

	//회원수정
	@Override
	public int memberUpdate(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberService memberUpdate() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = mdao.memberUpdate(mvo);
		System.out.println("res >> " + res);
		return res;
	}

	//회원삭제
	@Override
	public int memberDelete(String mno) {
		// TODO Auto-generated method stub
		System.out.println("MemberService memberDelete() 함수 진입 =======");
		System.out.println("mno >> " + mno);
		int res = mdao.memberDelete(mno);
		System.out.println("res >> " + res);
		return res;
	}

	//회원조회
	@Override
	public List<MemberVO> memberList(SearchCondition sc) {
		// TODO Auto-generated method stub
		System.out.println("MemberService memberList() 함수 진입 =======");
		System.out.println("sc >> " + sc);
		List<MemberVO> mList = mdao.memberList(sc);
		System.out.println("mList >> " + mList);
		return mList;
	}

	//회원 상세조회
	@Override
	public MemberVO memberOne(String mno) {
		// TODO Auto-generated method stub
		System.out.println("MemberService memberOne() 함수 진입 =======");
		System.out.println("mno >> " + mno);
		MemberVO mvo = mdao.memberOne(mno);
		System.out.println("mvo >> " + mvo);
		return mvo;
	}

	//아이디 중복 확인
	@Override
	public int idCheck(String mid) {
		// TODO Auto-generated method stub
		System.out.println("MemberService idCheck() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		int idchk = mdao.idCheck(mid);
		System.out.println("idchk >> " + idchk);
		return idchk;
	}
	
	//아이디 일치 회원 찾기
	@Override
	public MemberVO selectID(String mid) {
		// TODO Auto-generated method stub
		System.out.println("MemberService selectID() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		MemberVO mvo = mdao.selectID(mid);
		System.out.println("mvo >> " + mvo);
		return mvo;
	}

	//아이디 찾기
	@Override
	public String searchID(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberService searchID() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		String id = mdao.searchID(mvo);
		System.out.println("id >> " + id);
		return id;
	}

	//비밀번호 찾기
	@Override
	public String searchPW(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberService searchPW() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		String pw = mdao.searchPW(mvo);
		return pw;
	}

	//채번
	@Override
	public int maxno() {
		// TODO Auto-generated method stub
		System.out.println("MemberService maxno() 함수 진입 =======");
		int maxno = mdao.maxno();
		System.out.println("maxno >> " + maxno);
		return maxno;
	}

	//임시 비밀번호 발급
	@Override
	public int pwUpdate(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberService pwUpdate() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = mdao.pwUpdate(mvo);
		System.out.println("res >> " + res);
		return res;
	}

	@Override
	public int memberCnt(SearchCondition sc) {
		// TODO Auto-generated method stub
		System.out.println("MemberService memberCnt() 함수 진입 =======");
		System.out.println("sc >> " + sc);
		int cnt = mdao.memberCnt(sc);
		System.out.println("cnt >> " + cnt);
		return cnt;
	}


}
