package com.bankaccount.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bankaccount.dao.*;
import com.bankaccount.model.*;

@WebServlet("/Credit")
public class Credit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Credit() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		int creditAmount = Integer.parseInt(request.getParameter("txtCreditAmount"));
		PrintWriter out = response.getWriter();
		Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
		UserDAO userDao = new UserDAO(conn);
		
		HttpSession session = request.getSession(false);
		if(session != null && session.getAttribute("username") != null) {
		    String username = (String) session.getAttribute("username");
		    User u = (User) session.getAttribute("userobj");
		    userDao.displayDetails(u, username);
		
		    if(userDao.credit(u, creditAmount)) {
		        out.println("Amount Credited Successfully!");
		    } else {
		        out.println("Failed to credit amount.");
		    }
		} else {
		    out.println("Unauthorized or session expired.");
		}


	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
