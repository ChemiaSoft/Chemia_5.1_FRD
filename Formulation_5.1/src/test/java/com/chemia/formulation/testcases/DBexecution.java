package com.chemia.formulation.testcases;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class DBexecution {
        public static final String DB_URL = "jdbc:postgresql://10.106.100.234:5432/chemiadb";
		private static final String DB_USER = "postgres";
		private static final String DB_PASSWORD = "root";
		
	public static void main(String[] args) {
		
		
		String settingName = "IndividualTestAssignment";
		boolean newValue = true;
 
		String updateSQL = "UPDATE cpl.admin_global_configuration_values SET config_entity_value = ? WHERE config_entity_name = ?";
 
		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
				PreparedStatement pstmt = conn.prepareStatement(updateSQL)) {
 
			pstmt.setBoolean(1, newValue);
			pstmt.setString(2, settingName);
 
			int rowsAffected = pstmt.executeUpdate();
			assert rowsAffected > 0 : "No rows were updated. Check if the setting name exists.";
			System.out.println("Setting updated successfully.");
 
		} catch (SQLException e) {
			e.printStackTrace();
			assert false : "Database update failed: " + e.getMessage();
		}
	}
	
	

}

