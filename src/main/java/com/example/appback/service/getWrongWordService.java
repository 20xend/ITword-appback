package com.example.appback.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appback.entity.word;
import com.example.appback.mapper.appbackMapper;

@Service
public class getWrongWordService {
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public List<word> getWrongWord(Integer userId) {
		return appbackMapper.getWrongWord(userId);
	}
	
}
