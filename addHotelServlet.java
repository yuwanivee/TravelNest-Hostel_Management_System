package com.AddHotel;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.File;
import java.io.IOException;
import java.util.List;

@MultipartConfig
@WebServlet("/addHotelServlet")
public class addHotelServlet extends HttpServlet {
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
        String hotelName = request.getParameter("hotelName");
        String hotelType = request.getParameter("htype");
        String hdescription = request.getParameter("hdescription");
        Part filePart = request.getPart("himage");
        
        String fileName = extractFileName(filePart); // Use the utility method

        // Set the upload path and create directory if it doesn't exist
        String uploadDir = getServletContext().getRealPath("/images");
        File uploadDirFile = new File(uploadDir);
        if (!uploadDirFile.exists()) {
            uploadDirFile.mkdirs(); // Create the directory if it doesn't exist
        }
        String uploadPath = uploadDir + File.separator + fileName;
        filePart.write(uploadPath);

        boolean isTrue;

        // Log received data for debugging
        System.out.println("Received Hotel Name: " + hotelName);
        System.out.println("Received Hotel Type: " + hotelType);
        System.out.println("Received Hotel Description: " + hdescription);
        System.out.println("Received Image File Name: " + fileName);

        // Call HotelDButil to add hotel (update this method to include image handling)
        isTrue = HotelDButil.AddHotel(hotelName, hotelType, hdescription, fileName); // Pass image file name as an argument

        if (isTrue) {
            // Fetch all hotel details after the update
            List<hotel> hotelDetails = HotelDButil.getAllHotels(); // This fetches all hotels

            // Set the hotelDetails attribute to be used in the JSP
            request.setAttribute("hotelDetails", hotelDetails);

            // Forward to the hotelAcc.jsp page
            request.getRequestDispatcher("hotelAcc.jsp").forward(request, response);
        } else {
            // Forward to unsuccessful.jsp if the update fails
            request.getRequestDispatcher("unsuccess.jsp").forward(request, response);
        }
        
        
        //checking 
        List<hotel> hotelDetails = HotelDButil.getAllHotels(); // This fetches all hotels

        // Set the hotelDetails attribute to be used in the JSP
        request.setAttribute("hotelDetails", hotelDetails);

        // Forward to the hotelAcc.jsp page
        request.getRequestDispatcher("hotel.jsp").forward(request, response);
    }
}
