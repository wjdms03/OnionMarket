package com.brexa.used.member.service;

import java.util.List;

import com.brexa.used.comm.SearchCondition;
import com.brexa.used.member.vo.MemberVO;

public interface MemberService {
	public int memberJoin(MemberVO mvo); //회원등록
	public int memberUpdate(MemberVO mvo); //회원수정
	public int memberDelete(String mno); //회원삭제
	public List<MemberVO> memberList(SearchCondition sc); //회원리스트
	public MemberVO memberOne(String mno); //회원 상세조회
	public int idCheck(String mid);	//아이디 중복확인
	public MemberVO selectID(String mid); //아이디 일치 회원 찾기
	public String searchID(MemberVO mvo); //아이디 찾기
	public String searchPW(MemberVO mvo); //비밀번호 찾기
	public int maxno(); //채번 구하기
	public int pwUpdate(MemberVO mvo); //임시 비빌번호 저장
	public int memberCnt(SearchCondition sc); //회원수 카운트
}
