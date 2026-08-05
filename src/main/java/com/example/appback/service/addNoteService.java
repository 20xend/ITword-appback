package com.example.appback.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appback.mapper.appbackMapper;

@Service
public class addNoteService {
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public int addNote(Integer userId,Integer wordId) {
		return appbackMapper.insertImportWord(userId, wordId);
	}
	
}
