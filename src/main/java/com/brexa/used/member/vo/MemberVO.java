package com.brexa.used.member.vo;

import java.sql.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class MemberVO {
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private String mno;
	private String mname;
	private String mid;
	private String mpw;
	private String mbirth;
	private String mphone;
	private String mmail;
	private Date minsertdate;
	private Date mupdatedate;
	private String mdeleteyn;
	
	public MemberVO() {
		super();
	}
	
	public MemberVO(String mno, String mname, String mid, String mpw, String mbirth, String mphone, String mmail, Date minsertdate,
			Date mupdatedate, String mdeleteyn) {
		super();
		this.mno = mno;
		this.mname = mname;
		this.mid = mid;
		this.mpw = mpw;
		this.mbirth = mbirth;
		this.mphone = mphone;
		this.mmail = mmail;
		this.minsertdate = minsertdate;
		this.mupdatedate = mupdatedate;
		this.mdeleteyn = mdeleteyn;
	}

	public String getMno() {
		return mno;
	}

	public String getMname() {
		return mname;
	}
	
	public String getMid() {
		return mid;
	}

	public String getMpw() {
		return mpw;
	}

	public String getMbirth() {
		return mbirth;
	}

	public String getMphone() {
		return mphone;
	}

	public String getMmail() {
		return mmail;
	}

	public Date getMinsertdate() {
		return minsertdate;
	}

	public Date getMupdatedate() {
		return mupdatedate;
	}

	public String getMdeleteyn() {
		return mdeleteyn;
	}

	public void setMno(String mno) {
		this.mno = mno;
	}

	public void setMname(String mname) {
		this.mname = mname;
	}

	public void setMid(String mid) {
		this.mid = mid;
	}
	
	public void setMpw(String mpw) {
		this.mpw = mpw;
	}

	public void setMbirth(String mbirth) {
		this.mbirth = mbirth;
	}

	public void setMphone(String mphone) {
		this.mphone = mphone;
	}

	public void setMmail(String mmail) {
		this.mmail = mmail;
	}

	public void setMinsertdate(Date minsertdate) {
		this.minsertdate = minsertdate;
	}

	public void setMupdatedate(Date mupdatedate) {
		this.mupdatedate = mupdatedate;
	}

	public void setMdeleteyn(String mdeleteyn) {
		this.mdeleteyn = mdeleteyn;
	}

	@Override
	public String toString() {
		return "MemberVO [mno=" + mno + ", mname=" + mname + ",mid=" + mid + ", mpw=" + mpw + ", mbirth=" + mbirth 
				+ ", mphone=" + mphone + ", mmail=" + mmail + ", minsertdate=" + minsertdate + ", mupdatedate=" + mupdatedate
				+ ", mdeleteyn=" + mdeleteyn + "]";
	}
}
