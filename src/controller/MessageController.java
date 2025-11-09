package controller;
import view.*;
import java.util.ArrayList;
import model.*;

public class MessageController {
	public String logged_in_username;
	
	public static ArrayList<Message> listOfAllMessages() {
		return Message.listOfAllMessagesFromDatabase();
	}
	
	public ArrayList<Message> listOfAllOwnMessages() {
			return Message.listOfAllOwnMessagesFromDatabase(this.logged_in_username);
	}
	
	public boolean writeMessage(String content) {
		return new Message(content, this.logged_in_username).post();
	}
	
	public boolean deleteMessage(int id) {
		for (Message i: Message.listOfAllOwnMessagesFromDatabase(logged_in_username)) {
			if (i.get_id() == id) {
				return i.delete();
			}
		}
		return false;
	}
	
	public boolean set_logged_in_username(String username) {
		this.logged_in_username = username;
		MessageInterface messageInterface = new MessageInterface();
		messageInterface.showMessageInterfaceChoices(this);
		return true;
	}
}
