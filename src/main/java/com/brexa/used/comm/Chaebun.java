package com.brexa.used.comm;

import java.util.Calendar;

public class Chaebun {
	public static final String MEMBER = "M";
	public static final String ITEM = "I";
	public static final String WISH = "W";
	public static final String REPORT = "R";
	public static final String CHAT_ROOM = "T";
	public static final String CHAT_MSG = "C";
	
	public static String getDate() {
		System.out.println("Chaebun getDate() 함수 진입 =======");
		Calendar cal = Calendar.getInstance();
		String year = String.valueOf(cal.get(Calendar.YEAR));
		String month = String.valueOf(cal.get(Calendar.MONTH)+1);
		String day = String.valueOf(cal.get(Calendar.DAY_OF_MONTH));
		if(month.length() == 1) {
			month = "0" + month;
		}
		if(day.length() == 1) {
			day = "0" + day;
		}
		String date = year + month + day;
		System.out.println("date >> " + date);
		return date;
	}
	
	public static String getNo(int maxno) {
		System.out.println("Chaebun getNo() 함수 진입 =======");
		System.out.println("maxno >> " + maxno);
		String no = String.valueOf(maxno);
		if(no.length() == 1) {
			no = "00" + no;
		}else if(no.length() == 2) {
			no = "0" + no;
		}
		System.out.println("no >> " + no);
		return no;
	}
	
	//회원번호
	public static String getMno(int maxno) {
		System.out.println("Chaebun getMno() 함수 진입 =======");
		System.out.println("maxno >> " + maxno);
		String mno = Chaebun.MEMBER + Chaebun.getDate() + Chaebun.getNo(maxno);
		System.out.println("mno >> " + mno);
		return mno;
	}
	
	//상품번호
	public static String getItem(int maxno) {
		System.out.println("Chaebun getIno() 함수 진입 =======");
		System.out.println("maxno >> " + maxno);
		String ino = Chaebun.ITEM + Chaebun.getDate() + Chaebun.getNo(maxno);
		System.out.println("ino >> " + ino);
		return ino;
	}
	
	//찜번호
	public static String getWish(int maxno) {
		System.out.println("Chaebun getWish() 함수 진입 =======");
		System.out.println("maxno >> " + maxno);
		String wno = Chaebun.WISH + Chaebun.getDate() + Chaebun.getNo(maxno);
		System.out.println("wno >> " + wno);
		return wno;
	}
	
	//신고번호
	public static String getReport(int maxno) {
		System.out.println("Chaebun getReport() 함수 진입 =======");
		System.out.println("maxno >> " + maxno);
		String rno = Chaebun.REPORT + Chaebun.getDate() + Chaebun.getNo(maxno);
		System.out.println("rno >> " + rno);
		return rno;
	}
	
	// 채팅방 번호 (R + 날짜 + 000)
		public static String getRoomNo(int maxno) {
			System.out.println("Chaebun getRoomNo() 함수 진입 =======");
			System.out.println("maxno >> " + maxno);
			String roomNo = Chaebun.CHAT_ROOM + Chaebun.getDate() + Chaebun.getNo(maxno);
			System.out.println("roomNo >> " + roomNo);
			return roomNo;
		}

		// 채팅 메시지 번호 (C + 날짜 + 000)
		public static String getChatNo(int maxno) {
			System.out.println("Chaebun getChatNo() 함수 진입 =======");
			System.out.println("maxno >> " + maxno);
			String cno = Chaebun.CHAT_MSG + Chaebun.getDate() + Chaebun.getNo(maxno);
			System.out.println("cno >> " + cno);
			return cno;
		}
	   
	/*
	 * public static void main(String args[]) { Chaebun.getMno(1); }
	 */
}
