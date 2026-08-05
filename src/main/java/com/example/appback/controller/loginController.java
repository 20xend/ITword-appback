package com.example.appback.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.appback.entity.Account;
import com.example.appback.entity.LoginSet;
import com.example.appback.service.loginService;
import com.example.appback.service.signupService;

@RestController
@RequestMapping("/api/account")
public class loginController{
	
	@Autowired
	private loginService ls;
	@Autowired
	private signupService ss;
	
	@PostMapping("/log")
	public LoginSet login(
			@RequestBody Account account) {
		return ls.login(account.getUsername(), account.getPassword());
	}
	
	@PostMapping("/sign")
	public int signup(
			@RequestBody Account account) {
		return ss.signup(account.getUsername(), account.getPassword());
	}
	
}