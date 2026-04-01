package com.brexa.used.wish.vo;

public class WishVO {
	private String wno;
	private String mno;
	private String ino;
	
	public WishVO() {
		super();
	}

	public WishVO(String wno, String mno, String ino) {
		super();
		this.wno = wno;
		this.mno = mno;
		this.ino = ino;
	}

	public String getWno() {
		return wno;
	}

	public String getMno() {
		return mno;
	}

	public String getIno() {
		return ino;
	}

	public void setWno(String wno) {
		this.wno = wno;
	}

	public void setMno(String mno) {
		this.mno = mno;
	}

	public void setIno(String ino) {
		this.ino = ino;
	}

	@Override
	public String toString() {
		return "WishVO [wno=" + wno + ", mno=" + mno + ", ino=" + ino + "]";
	}
	
	
}
