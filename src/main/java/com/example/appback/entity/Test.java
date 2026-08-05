package com.example.appback.entity;

public class Test {

	private Integer testId;
	private Integer userId;
	private Integer score;
	public Integer getTestId() {
		return testId;
	}
	public void setTestId(Integer testId) {
		this.testId = testId;
	}
	public Integer getUserId() {
		return userId;
	}
	public void setUserId(Integer userId) {
		this.userId = userId;
	}
	public Integer getScore() {
		return score;
	}
	public void setScore(Integer score) {
		this.score = score;
	}
	public Test(Integer testId, Integer userId, Integer score) {
		super();
		this.testId = testId;
		this.userId = userId;
		this.score = score;
	}
	public Test() {
	}
	
	
	
}
