package com.example.appback.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appback.entity.word;
import com.example.appback.mapper.appbackMapper;


@Service
public class searchWordService{
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public List<word> selectWordByCategory(List<Integer> categories,String keyword,Integer userId){
		return appbackMapper.selectWordByCategory(categories,keyword,userId) ;
	}
	
}



