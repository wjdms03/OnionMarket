package com.brexa.used.member.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.brexa.used.comm.SearchCondition;
import com.brexa.used.member.vo.MemberVO;

@Repository
public class MemberDAOImpl implements MemberDAO{
	@Autowired
	private SqlSession session;
	private String namespace = "com.brexa.used.mapper.MemberMapper.";
	
	//회원가입
	@Override
	public int memberJoin(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO memberJoin() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = session.insert(namespace + "memberJoin", mvo);
		System.out.println("res >> " + res);
		return res;
	}

	//회원수정
	@Override
	public int memberUpdate(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO memberUpdate() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = session.update(namespace + "memberUpdate", mvo);
		System.out.println("res >> " + res);
		return res;
	}

	//회원삭제
	@Override
	public int memberDelete(String mno) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO memberDelete() 함수 진입 =======");
		System.out.println("mno >> " + mno);
		int res = session.update(namespace + "memberDelete", mno);
		System.out.println("res >> " + res);
		return res;
	}

	//회원조회
	@Override
	public List<MemberVO> memberList(SearchCondition sc) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO memberList() 함수 진입 =======");
		System.out.println("sc >> " + sc);
		List<MemberVO> mList = session.selectList(namespace + "memberList", sc);
		System.out.println("mList >> " + mList);
		return mList;
	}

	//회원 상세조회
	@Override
	public MemberVO memberOne(String mno) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO memberOne() 함수 진입 =======");
		System.out.println("mno >> " + mno);
		MemberVO mvo = session.selectOne(namespace + "memberOne", mno);
		System.out.println("mvo >> " + mvo);
		return mvo;
	}

	//아이디 중복 확인
	@Override
	public int idCheck(String mid) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO idCheck() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		int idchk = session.selectOne(namespace + "idCheck", mid);
		System.out.println("idchk >> " + idchk);
		return idchk;
	}

	//아이디 일치 회원 조회
	@Override
	public MemberVO selectID(String mid) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO selectID() 함수 진입 =======");
		System.out.println("mid >> " + mid);
		MemberVO mvo = session.selectOne(namespace + "selectID", mid);
		System.out.println("mvo >> " + mvo);
		return mvo;
	}
	
	//아이디 찾기
	@Override
	public String searchID(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO searchID() 함수 진입 ========");
		System.out.println("mvo >> " + mvo);
		String id = session.selectOne(namespace + "searchID", mvo);
		System.out.println("id >> " + id);
		return id;
	}

	//비밀번호 찾기
	@Override
	public String searchPW(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO searchPW() 함수 진입 ========");
		System.out.println("mvo >> " + mvo);
		String pw = session.selectOne(namespace + "searchPW", mvo);
		System.out.println("pw >> " + pw);
		return pw;
	}

	//채번
	@Override
	public int maxno() {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO maxno() 함수 진입 =======");
		int maxno = session.selectOne(namespace + "maxno");
		System.out.println("maxno >> " + maxno);
		return maxno;
	}

	//임시 비빌번호 발급
	@Override
	public int pwUpdate(MemberVO mvo) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO pwUpdate() 함수 진입 =======");
		System.out.println("mvo >> " + mvo);
		int res = session.update(namespace + "pwUpdate", mvo);
		System.out.println("res >> " + res);
		return res;
	}

	//회원수 카운트
	@Override
	public int memberCnt(SearchCondition sc) {
		// TODO Auto-generated method stub
		System.out.println("MemberDAO memberCnt() 함수 진입 =======");
		System.out.println("sc >> " + sc);
		int cnt = session.selectOne(namespace + "memberCnt", sc);
		System.out.println("cnt >> " + cnt);
		return cnt;
	}
}
