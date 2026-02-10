package AdminManagement;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AdminController {
	
	
	//Connect DB
		private static boolean isSuccess;
		private static Connection con = null;
		private static Statement stmt = null;
		private static ResultSet rs = null;
		
	
	
		
		//login validate
		
		public static List<AdminModel> loginValidate (String email , String password){
			
			ArrayList<AdminModel> admin = new ArrayList<>();
			
			
			try {
				
				//DB connection
				con=DBConnection.getConnection();
				stmt=con.createStatement();
				
				//SQL query
				
				String sql = "select * from admins where email='"+email+"' and password='"+password+"'";
				
				rs = stmt.executeQuery(sql);
				
				if(rs.next()) {
					
					int admin_id = rs.getInt(1);
					String  username = rs.getString(2);
					String emails = rs.getString(3);
					String passwords = rs.getString(4);
					String created_at = rs.getString(5);
					
					AdminModel u = new AdminModel(admin_id, username, emails, passwords, created_at);
					
					admin.add(u);
				}
				
			}catch (Exception e) {
				
				e.printStackTrace();
			}
			return admin;
		}
		
		
		// Verify Admin Login Function
		public static int verifyAdminLogin(String email, String password) {
		    int admin_id = -1;  // Initialize to -1 to indicate failed login
		    try {
		        // DB connection
		        con = DBConnection.getConnection();
		        stmt = con.createStatement();

		        // SQL query to check for matching username and password
		        String sql = "SELECT admin_id FROM admins WHERE email = '" + email + "' AND password = '" + password + "'";
		        rs = stmt.executeQuery(sql);

		        if (rs.next()) {
		            admin_id = rs.getInt("admin_id");  // Fetch the admin_id
		        }
		    } catch (SQLException e) {
		        e.printStackTrace();
		    }
		    return admin_id;  // Return the admin_id if found, otherwise -1
		}

		
		
		

}
