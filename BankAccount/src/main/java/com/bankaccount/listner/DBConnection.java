package com.bankaccount.listner;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class DBConnection implements ServletContextListener {
	Connection conn;
    public DBConnection() {
        
    }
    public void contextDestroyed(ServletContextEvent sce)  { 
         
    }
    public void contextInitialized(ServletContextEvent sce)  { 
    	try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_system","root", "Soham@pawar30");
			sce.getServletContext().setAttribute("DBConnection", conn);
			System.out.println("DB Connected");
		} catch (ClassNotFoundException | SQLException e) {
			
			e.printStackTrace();
		}
    	
    }
	
}
