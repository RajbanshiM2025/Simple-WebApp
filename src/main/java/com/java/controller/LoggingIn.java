package com.java.controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.java.model.UserModel;
import com.java.services.Actions;
import com.java.services.ActionsImpl;

/**
 * Servlet implementation class LoggingIn
 */
@WebServlet("/LoggingIn")
public class LoggingIn extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoggingIn() {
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
	
	UserModel model = new UserModel();

	Actions obj=  new ActionsImpl();
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		String uname= request.getParameter("username");
		String upass = request.getParameter("password");
		
		System.out.println(uname);
		System.out.println(upass);
		

		model.setUsername(uname);
		model.setPassword(upass);
		
		boolean login = false ;
		try {
			login= obj.check(uname, upass);
			
			if(login==true) {
				 request.setAttribute("action", login);
				System.out.println("Success");
				  RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
	              rd.forward(request, response);
				 
			}else {
				System.out.println("Fail");
				 request.setAttribute("action", login);
				RequestDispatcher rd = request.getRequestDispatcher("LogIn.jsp");
                rd.forward(request, response);
			}
			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	}

}
