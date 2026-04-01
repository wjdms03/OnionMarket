package com.brexa.used.report.vo;

public class ReportVO {
	private String rno;
	private String mno;
	private int rcnt;
	private String mid; // 신고 당한 사람의 아이디를 담기 위해 추가
	
	public ReportVO() {
		super();
	}

	public ReportVO(String rno, String mno, int rcnt) {
		super();
		this.rno = rno;
		this.mno = mno;
		this.rcnt = rcnt;
	}

	public String getRno() {
		return rno;
	}

	public String getMno() {
		return mno;
	}

	public int getRcnt() {
		return rcnt;
	}
	
	public String getMid() {
	      return mid;
	   }

	public void setRno(String rno) {
		this.rno = rno;
	}

	public void setMno(String mno) {
		this.mno = mno;
	}

	public void setRcnt(int rcnt) {
		this.rcnt = rcnt;
	}
	
	public void setMid(String mid) {
	      this.mid = mid;
	   }

	@Override
	public String toString() {
		return "ReportVO [rno=" + rno + ", mno=" + mno + ", rcnt=" + rcnt + "]";
	}
	
	
}
