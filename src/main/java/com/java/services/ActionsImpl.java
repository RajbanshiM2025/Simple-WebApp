package com.java.services;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.java.conn.Connect;
import com.java.model.UserModel;

public class ActionsImpl implements Actions{

	PreparedStatement p = null ;
	
	@Override
	public void enter(UserModel model) throws Exception {
		// TODO Auto-generated method stub
		String sql = "insert into register(username,email,pass,filepath) values (?, ?, ?,?)";
		p=Connect.getConn().prepareStatement(sql);
		p.setString(1, model.getUsername());
		p.setString(2, model.getEmail());
		p.setString(3, model.getPassword());
		p.setString(4, model.getFilepath());

        p.executeUpdate();
	}

	@Override
	public boolean check(String uname, String password) throws Exception  {
		// TODO Auto-generated method stub
		
		String sql = "select username from register where username = ? and pass=?";
			p=Connect.getConn().prepareStatement(sql);
			p.setString(1, uname);
	        p.setString(2, password);
	        ResultSet rs=  p.executeQuery();
	
		return rs.next();

	}
}
