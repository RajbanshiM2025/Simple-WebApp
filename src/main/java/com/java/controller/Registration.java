package com.java.controller;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;

import com.java.model.UserModel;
import com.java.services.Actions;
import com.java.services.ActionsImpl;

/**
 * Servlet implementation class Register
 */
@WebServlet("/Registration")

@MultipartConfig 

public class Registration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Registration() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
		String uname= request.getParameter("username");
		String uemail = request.getParameter("email");
		String upass = request.getParameter("password");
        Part imgpart = request.getPart("img");
		
		String filename = Paths.get(imgpart.getSubmittedFileName()).getFileName().toString();
	String filepath = getServletContext().getRealPath("")+File.separator+"Images";		
	File imgfile = new File(filepath);
	if(!imgfile.exists()) {
			imgfile.mkdirs();
		}
		
		String ufilename = null ;
		if(filename!=null && !filename.trim().isEmpty()) {
			ufilename = System.currentTimeMillis()+"_"+filename;
		String imgpath = filepath+File.separator+ufilename;
		
          try(InputStream stream = imgpart.getInputStream()) {
       	   Files.copy(stream, Paths.get(imgpath));
           }catch(Exception e){
        	   System.out.println(e);
        	          }
		}
		
		
		UserModel model = new UserModel();
		model.setUsername(uname);
		model.setEmail(uemail);
		model.setPassword(upass);
		model.setFilepath(ufilename);
	
		
		Actions obj = new ActionsImpl();
		try {
			obj.enter(model);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}
