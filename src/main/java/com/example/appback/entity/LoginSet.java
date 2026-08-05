package com.example.appback.entity;

public class LoginSet {

	private int userid;	
	private int fontsize;
	private String backgroundColor;
	public int getUserid() {
		return userid;
	}
	public void setUserid(int userid) {
		this.userid = userid;
	}
	public int getFontsize() {
		return fontsize;
	}
	public void setFontsize(int fontsize) {
		this.fontsize = fontsize;
	}
	public String getBackgroundColor() {
		return backgroundColor;
	}
	public void setBackgroundColor(String backgroundColor) {
		this.backgroundColor = backgroundColor;
	}
	public LoginSet(int userid, int fontsize, String backgroundColor) {
		super();
		this.userid = userid;
		this.fontsize = fontsize;
		this.backgroundColor = backgroundColor;
	}
	

}
