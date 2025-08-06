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

import com.bankaccount.dao.UserDAO;
import com.bankaccount.model.User;


@WebServlet("/Debit")
public class Debit extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public Debit() {
        super();
       
    }
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
		 int  debitAmount = Integer.parseInt(request.getParameter("txtDebitAmount"));
		 PrintWriter out = response.getWriter();
		 Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
		 UserDAO userDao = new UserDAO(conn);
		 
		 HttpSession session = request.getSession(false);
		 if(session != null && session.getAttribute("username") != null) {
			 String username = (String) session.getAttribute("username");
			 User u = (User) session.getAttribute("userobj");
			    userDao.displayDetails(u, username);
			    String status = userDao.debit(u, debitAmount);
			    switch(status) {
			    case "TRUE" : out.print("Amount Debited Successfully");
			    				  break;
			    case "FALSE" :out.print("Failed to Debit Amount");
			                   break;
			    case "Low balance" : out.print("Low Balance.. Failed To Debit");
			                         break; 
			    }
		 }
		 else {
			 out.println("Unauthorized or session expired.");
		 }
		 
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		doGet(request, response);
	}

}


