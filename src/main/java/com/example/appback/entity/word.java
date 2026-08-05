package com.example.appback.entity;

public class word{
	
	private int wordId;
	private String japanese;
	private String chinese;
	private String category;
	private Boolean isMarked;
	public int getWordId() {
		return wordId;
	}
	public void setWordId(int wordId) {
		this.wordId = wordId;
	}
	public String getJapanese() {
		return japanese;
	}
	public void setJapanese(String japanese) {
		this.japanese = japanese;
	}
	public String getChinese() {
		return chinese;
	}
	public void setChinese(String chinese) {
		this.chinese = chinese;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public Boolean getIsMarked() {
		return isMarked;
	}
	public void setIsMarked(Boolean isMarked) {
		this.isMarked = isMarked;
	}
	public word(int wordId, String japanese, String chinese, String category, Boolean isMarked) {
		super();
		this.wordId = wordId;
		this.japanese = japanese;
		this.chinese = chinese;
		this.category = category;
		this.isMarked = isMarked;
	}
	public word(int wordId, String japanese, String chinese, String category) {
		super();
		this.wordId = wordId;
		this.japanese = japanese;
		this.chinese = chinese;
		this.category = category;
	}
	
	
	
	
}