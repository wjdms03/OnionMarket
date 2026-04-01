package com.brexa.used.item.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.brexa.used.comm.SearchCondition;
import com.brexa.used.item.vo.ItemVO;

@Service
public interface ItemService {
	public int itemWrite(ItemVO ivo); //등록
	public int itemUpdate(ItemVO ivo); //수정
	public int itemDelete(String ino); //삭제
	public List<ItemVO> itemList(SearchCondition sc); //목록
	public List<ItemVO> itemOne(String ino); //상세
	public int itemMaxno(); //채번
	public int itemCnt(String ino); //조회수
	public int itemCount(SearchCondition sc); //전체 상품 수
	public int report(String ino); //사기신고
	public String pkChk(String ino); //비밀번호 확인
	
	//아마 구현할듯
	public int itemLike(String ino); //찜
	public List<ItemVO> myItemList(String iid); //내 글
}
