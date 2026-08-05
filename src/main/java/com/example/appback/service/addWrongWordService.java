package com.example.appback.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appback.mapper.appbackMapper;

@Service
public class addWrongWordService {
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public int addWrongWrod(Integer sessionId,Integer wordId,Integer userId) {
		return appbackMapper.insertWrongWord(sessionId, wordId, userId);
	}
	
}
