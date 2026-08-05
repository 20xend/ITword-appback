package com.example.appback.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.appback.entity.LoginSet;
import com.example.appback.mapper.appbackMapper;


@Service
public class loginService{
	
	@Autowired
	private appbackMapper appbackMapper;
	
	public LoginSet login (String username,String password){
		return appbackMapper.login(username, password);
	}
	
}



