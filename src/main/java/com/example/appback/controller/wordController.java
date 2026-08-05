package com.example.appback.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.appback.entity.word;
import com.example.appback.service.addNoteService;
import com.example.appback.service.addTestService;
import com.example.appback.service.addWrongWordService;
import com.example.appback.service.getImportWordService;
import com.example.appback.service.getWrongWordService;
import com.example.appback.service.searchWordService;

@RestController
@RequestMapping("/api/word")
public class wordController{
	
	@Autowired
	private searchWordService sws;
	@Autowired
	private addNoteService ans;
	@Autowired 
	private getImportWordService giws;
	@Autowired
	private addTestService ats;
	@Autowired
	private addWrongWordService awws;
	@Autowired
	private getWrongWordService gwws;
	
	
	@GetMapping("/select")
	public List<word> searchWord(
			@RequestParam(required = false) List<Integer> categories,
			@RequestParam(required = false) String keyword,
			@RequestParam Integer userId
			){
	    if(keyword == null) {
	        keyword = "";
	    }

		return sws.selectWordByCategory(categories,keyword,userId);
	}
	
	@GetMapping("/mark")
	public int addNote(
			@RequestParam Integer userId,
			@RequestParam Integer wordId) {
		return ans.addNote(userId, wordId);
			}
	
	@GetMapping("/getmark")
	public List<word> getImportWord(
			@RequestParam Integer userId){
		return giws.getImportWord(userId);
	}
	
	@GetMapping("/test")
	public int addTest(
			@RequestParam Integer userId,
			@RequestParam Integer score) {
		return ats.insertTestSessions(userId, score);
	}
	
	@GetMapping("/wrong")
	public int addWrong(
			@RequestParam Integer sessionId,
			@RequestParam Integer wordId,
			@RequestParam Integer userId) {
		return awws.addWrongWrod(sessionId, wordId, userId);
	}
	
	@GetMapping("/getwrong")
	public List<word> getwrong(
			@RequestParam Integer userId){
		return gwws.getWrongWord(userId);
	}
		
}