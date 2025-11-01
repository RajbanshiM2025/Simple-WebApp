package com.java.services;

import java.util.List;

import com.java.model.UserModel;

public interface Actions {

	public void enter(UserModel model) throws Exception;
	public boolean check(String uname, String password) throws Exception ;
	
}
