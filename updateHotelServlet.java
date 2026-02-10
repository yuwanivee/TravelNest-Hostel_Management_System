package com.AddHotel;







/*import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/updateHotelServlet")
public class updateHotelServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
 
    public updateHotelServlet() {
        super();
   
    }


	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
	/*	String idhotel=request.getParameter("idhotel");
		String hotelName= request.getParameter("hname");
		String hotelType=request.getParameter("htype");
		String hdescription=request.getParameter("hdescription");
	
		 
		 boolean isTrue;
		 
		 isTrue=HotelDButil.updateHotel(idhotel, hotelName, hotelType, hdescription);
		 
			if(isTrue == true) {
				RequestDispatcher dis = request.getRequestDispatcher("hotelAcc.jsp");
				dis.forward(request, response);
			} else {
				RequestDispatcher dis2 = request.getRequestDispatcher("unsuccess.jsp");
				dis2.forward(request, response);
			}
		
	}

}*/

/*
@WebServlet("/UpdateHotelServlet")
public class updateHotelServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Get the parameters from the form
        int idhotel = Integer.parseInt(request.getParameter("idhotel"));
        String hotelName = request.getParameter("hotelName");
        String hotelType = request.getParameter("hotelType");
        String hDescription = request.getParameter("hDescription");

        // Update the hotel details in the database
        HotelDButil hotelDButil = new HotelDButil();
        boolean success = hotelDButil.updateHotel(idhotel, hotelName, hotelType, hDescription);

        // Redirect or show success message
        if (success) {
            response.sendRedirect("updatedHotelAcc.jsp"); // Redirect to a list page after update
        } else {
            response.getWriter().println("Error updating hotel.");
        }
    }
}
*/
import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@MultipartConfig
@WebServlet("/updateHotelServlet")
public class updateHotelServlet extends HttpServlet {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        // Retrieve parameters from the request
        String id = request.getParameter("idhotel");
        String hotelName = request.getParameter("hotelName");
        String hotelType = request.getParameter("hotelType");
        String description = request.getParameter("hDescription");
        
        String idhotel = request.getParameter("idhotel");

        if (idhotel == null || idhotel.isEmpty()) {
            // Handle the case where id is missing, perhaps forward to an error page
            System.out.println("ID is null or empty.");
            request.setAttribute("errorMessage", "Hotel ID is missing.");
            RequestDispatcher dispatcher = request.getRequestDispatcher("unsuccess.jsp");
            dispatcher.forward(request, response);
            return;
        }

        // Call the DB utility method to update the hotel (without image handling)
        boolean isUpdated = HotelDButil.updateHotel(
            Integer.parseInt(id), 
            hotelName, 
            hotelType, 
            description
        );

        // If the update was successful, forward to the hotelAcc.jsp page
        if (isUpdated) {
            // Fetch all updated hotel details
            List<hotel> hotelDetails = HotelDButil.getAllHotels(); // Ensure your class name is correct
            request.setAttribute("hotelDetails", hotelDetails);

            // Forward to the hotelAcc.jsp page to display updated details
            RequestDispatcher dispatcher = request.getRequestDispatcher("hotelAcc.jsp");
            dispatcher.forward(request, response);
        } else {
            // Forward to an error page if the update fails
            RequestDispatcher dispatcher = request.getRequestDispatcher("unsuccess.jsp");
            dispatcher.forward(request, response);
        }
    }
}













