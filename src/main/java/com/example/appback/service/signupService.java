package com.example.appback.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.appback.entity.Account;
import com.example.appback.mapper.appbackMapper;


@Service
public class signupService{
	
	@Autowired
	private appbackMapper appbackMapper;
	
	@Transactional
	public int signup (String username,String password){
		
		Account account = new Account();
		account.setUsername(username);
		account.setPassword(password);
		int row = appbackMapper.signup(account);
		appbackMapper.insertDefaultSet(account.getUserId(),"15","blue");
		return  row;
		
	}
	
}



