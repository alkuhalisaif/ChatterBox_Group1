package model;

import java.util.*;

public class Message {
	private int id;
	private String content;
	private String owner_username;
	
	
	public Message(String content, String owner_username) {
		this.content = content;
		this.owner_username = owner_username;
	}
	
	public Message(int id, String content, String owner_username) {
		this.id = id;
		this.content = content;
		this.owner_username = owner_username;
	}
	
	public boolean set_content(String content) {
		this.content = content;
		return true;
	}
	
	public String get_content() {
		return this.content;
	}
	
	public int get_id() {
		return this.id;
	}
	
	public String get_owner_username() {
		return this.owner_username;
	}
	
	public boolean delete() {
		try {
			MessageDAO dao = new MessageDAO();
			dao.deleteMessage(this.id, this.owner_username);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public boolean post() {
		try {
			MessageDAO dao = new MessageDAO();
			dao.addNewMessage(this.content, this.owner_username);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}
	
	public static ArrayList<Message> listOfAllMessagesFromDatabase() {
		try {
			return new MessageDAO().findAllMessagesFromDatabase();
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}
	
	public static ArrayList<Message> listOfAllOwnMessagesFromDatabase(String logged_in_username) {
		try {
			return new MessageDAO().findAllOwnMessagesFromDatabase(logged_in_username);
		} catch (Exception e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}
	
	public String toString() {
		return "ID: " + this.id + ", owner_username: " + this.owner_username + ", content: " + this.content;
	}
	
}
