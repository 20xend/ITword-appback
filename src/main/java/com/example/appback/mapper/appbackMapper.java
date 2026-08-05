package com.example.appback.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.appback.entity.word;
import com.example.appback.entity.Account;
import com.example.appback.entity.LoginSet;
import com.example.appback.entity.Test;

@Mapper
public interface appbackMapper{
	List<word> selectWordByCategory(@Param("categories")List<Integer> categories,@Param("keyword")String keyword,@Param("userId")Integer userId);
	LoginSet login(@Param("username")String username,@Param("password")String password);
	int signup(Account account);
	int insertDefaultSet(@Param("userId") Integer userId,@Param("fontSize") String fontSize,@Param("backgroundColor") String backgroundColor);
	int insertImportWord(@Param("userId")Integer userId,@Param("wordId")Integer wordId);
	List<word> getImportWord(Integer userId);
	int insertTestSessions(Test test );
	int insertWrongWord(@Param("sessionId")Integer sessionId,@Param("wordId")Integer wordId,@Param("userId")Integer userId);
	List<word> getWrongWord(@Param("userId")Integer userId);
}