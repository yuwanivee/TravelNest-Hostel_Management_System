package com.AddHotel;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

@MultipartConfig
@WebServlet("/viewhotelservlet")
public class viewhotelservlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Utility method to extract file name from the Part header
    private String extractFileName(Part part) {
        String contentDisp = part.getHeader("Content-Disposition");
        String[] items = contentDisp.split(";");
        for (String s : items) {
            if (s.trim().startsWith("filename")) {
                // Extracts filename="file.ext"
                String filename = s.substring(s.indexOf('=') + 1).trim().replace("\"", "");
                // For IE browsers, extract only the file name, not the entire path
                return filename.substring(filename.lastIndexOf(File.separator) + 1);
            }
        }
        return "";
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve hotel details from request
       
       

        // Call HotelDButil to add hotel (update this method to include image handling)
      
        
        
        //checking 
        List<hotel> hotelDetails = HotelDButil.getAllHotels(); // This fetches all hotels

        // Set the hotelDetails attribute to be used in the JSP
        request.setAttribute("hotelDetails", hotelDetails);

        // Forward to the hotelAcc.jsp page
        request.getRequestDispatcher("hotel.jsp").forward(request, response);
    }
    
protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  //checking 
    List<hotel> hotelDetails = HotelDButil.getAllHotels(); // This fetches all hotels

    // Set the hotelDetails attribute to be used in the JSP
    request.setAttribute("hotelDetails", hotelDetails);

    // Forward to the hotelAcc.jsp page
    request.getRequestDispatcher("hotel.jsp").forward(request, response);
		
	}
}
