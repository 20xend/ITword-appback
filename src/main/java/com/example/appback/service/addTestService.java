package com.example.appback.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appback.entity.Test;
import com.example.appback.mapper.appbackMapper;

@Service
public class addTestService {
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public int insertTestSessions (Integer userId,Integer score ){
		
		Test test = new Test();
		test.setUserId(userId);
		test.setScore(score);
		appbackMapper.insertTestSessions(test);
		int testId = test.getTestId();
		return testId;
	}
	
}