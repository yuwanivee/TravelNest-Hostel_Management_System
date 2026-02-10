package com.AddHotel;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;



@WebServlet("/deleteHotelServlet")
public class deleteHotelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		response.getWriter().append("Served at: ").append(request.getContextPath());}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		 String idhotel = request.getParameter("id");

	        boolean isDeleted = HotelDButil.deleteHotel(Integer.parseInt(idhotel));

	        if (isDeleted) {
	            // After deletion, refresh hotel list
	            List<hotel> hotelDetails = HotelDButil.getHotel();
	            request.setAttribute("hotelDetails", hotelDetails);
	            RequestDispatcher dispatcher = request.getRequestDispatcher("hotelAcc.jsp");
	            dispatcher.forward(request, response);
	        } else {
	            RequestDispatcher dis2 = request.getRequestDispatcher("unsuccess.jsp");
	            dis2.forward(request, response);
	        }
	}

}
