package com.example.appback.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appback.entity.word;
import com.example.appback.mapper.appbackMapper;

@Service
public class getImportWordService {
	
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public List<word> getImportWord(Integer userId){
		return appbackMapper.getImportWord(userId);
	}

}
