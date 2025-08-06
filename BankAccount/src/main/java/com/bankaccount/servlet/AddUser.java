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


@WebServlet("/AddUser")
public class AddUser extends HttpServlet {
	private static final long serialVersionUID = 1L;
   
    public AddUser() {
        super();
        
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.getWriter().append("Served at: ").append(request.getContextPath());
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		Connection conn = (Connection) getServletContext().getAttribute("DBConnection");
		UserDAO userDao = new UserDAO(conn);
		HttpSession session = request.getSession(false);
		if(session !=null && session.getAttribute("username") !=null) {
			String user = (String) session.getAttribute("username");
			User u = (User) session.getAttribute("userobj");
			out.print(user);
			userDao.addUser(u);
		}
	}

}
