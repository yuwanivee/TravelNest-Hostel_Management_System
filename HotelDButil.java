package com.AddHotel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mysql.jdbc.Statement;

public class HotelDButil {
    private static Connection con = null;
    
    // Add hotel
    public static boolean AddHotel(String hotelName, String hotelType, String hDescription, String fileName) {
        boolean isSuccess = false;
        PreparedStatement pstmt = null;

        try {
            con = DBconnect.getConnection(); // Assuming DBconnect is your database connection class
            String sql = "INSERT INTO hotel (hotelName, hotelType, hDescription, himage) VALUES (?, ?, ?, ?)";
            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, hotelName);
            pstmt.setString(2, hotelType);
            pstmt.setString(3, hDescription);
            pstmt.setString(4, fileName); // Set the image file name to be stored

            int rowsAffected = pstmt.executeUpdate();
            isSuccess = rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return isSuccess;
    }

   


    // Read data for one hotel
    public static List<hotel> getHotel() {
        List<hotel> hotelList = new ArrayList<>();
        Connection con = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            con = DBconnect.getConnection(); // Ensure your DB connection class is correct
            String sql = "SELECT * FROM hotel"; // Fetch all hotels
            pstmt = con.prepareStatement(sql);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                // Create new Hotel object, including imageFile
            	hotel hotel = new hotel(
                    rs.getInt("idhotel"),
                    rs.getString("hotelName"),
                    rs.getString("hotelType"),
                    rs.getString("hDescription"),
                    rs.getString("himage") // Fetch and set image file name
                );

                hotelList.add(hotel); // Add to the list
            }
        } catch (SQLException e) {
            e.printStackTrace(); // Consider logging this in a more sophisticated way
        } finally {
            // Close resources to prevent memory leaks
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return hotelList; // Return the list of hotels
    }
   
    
    
    
   //show all hotels in DB
    public static List<hotel> getAllHotels() {
        List<hotel> hotelList = new ArrayList<>();
        PreparedStatement pstmt = null;    
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // Establish the database connection
            con = DBconnect.getConnection();

            // SQL query to retrieve all hotel records
            String sql = "SELECT * FROM hotel";
            stmt = (Statement) con.createStatement();
            rs = stmt.executeQuery(sql);

            // Iterate through the result set and populate the list
            while (rs.next()) {
                // Create a hotel object and set its properties
            	hotel hotel = new hotel(
                    rs.getInt("idhotel"),              // ID of the hotel
                    rs.getString("hotelName"),         // Name of the hotel
                    rs.getString("hotelType"),         // Type of the hotel
                    rs.getString("hDescription"),      // Description of the hotel
                    rs.getString("himage")          // Image file name of the hotel
                );

                // Add the hotel object to the list
                hotelList.add(hotel);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            // Close all resources
            try {
                if (rs != null) rs.close();
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        // Return the list of all hotels
        return hotelList;
    }
    
    // update hotel
    public static boolean updateHotel(int idhotel, String hotelName, String hotelType, String description) {
        
        PreparedStatement pstmt = null;

        try {
            // Establish the database connection
            con = DBconnect.getConnection();

            // SQL query to update only the hotel details (without image)
            String sql = "UPDATE hotel SET hotelName = ?, hotelType = ?, hDescription = ? WHERE idhotel = ?";

            // Prepare the statement with the SQL query
            pstmt = con.prepareStatement(sql);

            // Set the values for the prepared statement
            pstmt.setString(1, hotelName);
            pstmt.setString(2, hotelType);
            pstmt.setString(3, description);
            pstmt.setInt(4, idhotel); // Set the ID parameter for the WHERE clause

            // Execute the update query
            int rowsUpdated = pstmt.executeUpdate();

            // Return true if the update was successful, false otherwise
            return rowsUpdated > 0; 

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Error executing update: " + e.getMessage());
            return false; // Return false if an exception occurred
        } finally {
            // Close resources
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
              
            }
        }
    }


        
    
    
    //delete hotel
    public static boolean deleteHotel(int idhotel) {
        boolean isSuccess = false;
        Connection con = null;
        PreparedStatement pstmt = null;

        try {
            con = DBconnect.getConnection();
            String sql = "DELETE FROM hotel WHERE idhotel=?";
            pstmt = con.prepareStatement(sql);
            pstmt.setInt(1, idhotel);
            int result = pstmt.executeUpdate();

            if (result > 0) {
                isSuccess = true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return isSuccess;
    }


    
    
}
    
    
    
    
    
    
    
   /* public boolean updateHotel(int idhotel, String hotelName, String hotelType, String hDescription) {
        String sql = "UPDATE hotel SET hotelName = ?, hotelType = ?, hDescription = ? WHERE idhotel = ?";
        try {
        		con = DBconnect.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);

            // Set the values for the query
            stmt.setString(1, hotelName);
            stmt.setString(2, hotelType);
            stmt.setString(3, hDescription);
            stmt.setInt(4, idhotel);

            // Execute the update
            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0; // Returns true if update is successful
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    public hotel getHotelById(int idhotel) {
        String sql = "SELECT * FROM hotel WHERE idhotel = ?";
        hotel hotel = null;
        try {con = DBconnect.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql); 

            stmt.setInt(1, idhotel);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                hotel = new hotel(rs.getInt("idhotel"), rs.getString("hotelName"), rs.getString("hotelType"), rs.getString("hDescription"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return hotel;
    }*/
   /* public boolean updateHotel(int id, String name, String type, String description) {
        boolean rowUpdated = false;
        String updateQuery = "UPDATE hotels SET hotelName = ?, hotelType = ?, hDescription = ? WHERE idhotel = ?";
        
        try {
        	con = DBconnect.getConnection();
            PreparedStatement statement = con.prepareStatement(updateQuery);
            statement.setString(1, name);
            statement.setString(2, type);
            statement.setString(3, description);
            statement.setInt(4, id);

            rowUpdated = statement.executeUpdate() > 0;
            con.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rowUpdated;
    }
   

    
}
*/





