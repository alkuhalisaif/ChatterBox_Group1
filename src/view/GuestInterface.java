package view;
import controller.*;
import model.Message;

public class GuestInterface {
	public static boolean showAllMessages() {
		for (Message i: MessageController.listOfAllMessages()) {
			System.out.println("________________\n\nID: "+ i.get_id() + "\nAuthor: " + i.get_owner_username() + "\nContent: " + i.get_content() + "\n________________");
		}
		return true;
	}
}
