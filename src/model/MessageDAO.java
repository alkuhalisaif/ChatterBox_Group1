package model;
import java.util.*;
import java.sql.*;

public class MessageDAO {
	private Connection conn;
	private static String DB_URL = "jdbc:sqlite:" + System.getProperty("user.dir") + ("/database/chatterbox.db");
	
	private Connection getConnection() {
		try {
			conn = DriverManager.getConnection(DB_URL);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conn;
	}
	
	public ArrayList<Message> findAllMessagesFromDatabase() throws SQLException {
		Connection conn = getConnection();
		Statement stmt = conn.createStatement();
		
		String querySQL = "SELECT * FROM messages";
		ResultSet rs = stmt.executeQuery(querySQL);
		
		ArrayList<Message> messages = new ArrayList<>();
		
		while (rs.next()) {
			int messageID = rs.getInt("id");
			String messageContent = rs.getString("content");
			String messageOwner = rs.getString("owner_username");
			messages.add(new Message(messageID, messageContent, messageOwner));
		}
		
		rs.close();
		stmt.close();
		conn.close();
		
		return messages;
	}
	
	public ArrayList<Message> findAllOwnMessagesFromDatabase(String owner_username) throws SQLException {
		Connection conn = getConnection();
		Statement stmt = conn.createStatement();
		
		String querySQL = "Select * FROM messages WHERE owner_username = '" + owner_username + "';";
		ResultSet rs = stmt.executeQuery(querySQL);
		
		ArrayList<Message> messages = new ArrayList<>();
		
		while (rs.next()) {
			int messageID = rs.getInt("id");
			String messageContent = rs.getString("content");
			String messageOwner = rs.getString("owner_username");
			messages.add(new Message(messageID, messageContent, messageOwner));
		}
		
		rs.close();
		stmt.close();
		conn.close();
		
		return messages;
	}
	
	public int addNewMessage(String content, String owner_username) throws SQLException {
		Connection conn = getConnection();
		
		String insertSQL = "INSERT INTO messages(content, owner_username) VALUES('" + content + "','" + owner_username + "');";
		Statement stmt = conn.createStatement();
		int insertStatus = stmt.executeUpdate(insertSQL);
		
		stmt.close();
		conn.close();
		
		return insertStatus;
	}
	
	public int deleteMessage(int id, String owner_username) throws SQLException {
		Connection conn = getConnection();
		String deleteSQL = "DELETE FROM messages WHERE id=" + id + " AND owner_username='" + owner_username + "';";
		Statement stmt = conn.createStatement();
		int deleteStatus = stmt.executeUpdate(deleteSQL);
		
		stmt.close();
		conn.close();
		
		return deleteStatus;
	}
	
}
