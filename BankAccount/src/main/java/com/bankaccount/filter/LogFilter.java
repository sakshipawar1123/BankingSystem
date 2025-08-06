package com.bankaccount.filter;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletContext;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bankaccount.dao.UserDAO;
import com.bankaccount.model.User;


@WebFilter("/Login")
public class LogFilter extends HttpFilter implements Filter {
       
   
    public LogFilter() {
        super();
        
    }

	
	public void destroy() {
		
	}

	
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		 HttpServletRequest req = (HttpServletRequest) request;
	     HttpServletResponse res = (HttpServletResponse) response;
	     PrintWriter out = res.getWriter();
	        
	        String username = req.getParameter("txtUName");
	        String password = req.getParameter("txtUPass");

	        // Get DB connection from servlet context
	        ServletContext context = req.getServletContext();
	        Connection conn = (Connection) context.getAttribute("DBConnection");

	        // Check credentials via DAO
	        User u = new User();
	        UserDAO udao = new UserDAO(conn);
	        boolean isValid = udao.validateLogin(u, username, password);

	        res.setContentType("text/plain");

	        if (isValid) {
	            HttpSession session = req.getSession();
	            session.setAttribute("username", username);
	            session.setAttribute("userobj",u);
	            out.print("true");
	            chain.doFilter(request, response);
	        } else {
	            out.print("false");
	        }
	}

	
	public void init(FilterConfig fConfig) throws ServletException {
		
	}

}
