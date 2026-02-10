package com.login;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/loginServlet")
public class loginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				try {
					PrintWriter out=response.getWriter();
					Class.forName("com.mysql.jdbc.Driver");
					Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/hoteldb","root","1234");
					String username=request.getParameter("username");
					String password=request.getParameter("password");
					PreparedStatement ps=con.prepareStatement("select * from login where username=? and password=?");
					ps.setString(1, username);
					ps.setString(2, password);
					ResultSet rs =ps.executeQuery();
					if(rs.next()) {
						RequestDispatcher rd= request.getRequestDispatcher("Home.jsp");
						rd.forward(request, response);
					}
					else {
						out.println("Login failed!!!!!");
						out.println("<a href=login.jsp>TRY AGAIN!!</a>");
						
					}
					
					
				} catch (ClassNotFoundException e) {
					
					e.printStackTrace();
				} catch (SQLException e) {
					
					e.printStackTrace();
				}

	}

}
