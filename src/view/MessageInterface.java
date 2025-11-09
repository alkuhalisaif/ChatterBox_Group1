package view;
import java.util.*;
import controller.*;
import model.*;

public class MessageInterface {
	
	public boolean showAllMessages() {
		for (Message i: MessageController.listOfAllMessages()) {
			System.out.println("________________\n\nID: "+ i.get_id() + "\nAuthor: " + i.get_owner_username() + "\nContent: " + i.get_content() + "\n________________");
		}
		return true;
	}
	
	public boolean showAllOwnMessages(MessageController messageControllerObject) {
		for (Message i: messageControllerObject.listOfAllOwnMessages()) {
			System.out.println("________________\n\nID: "+ i.get_id() + "\nAuthor: " + i.get_owner_username() + "\nContent: " + i.get_content() + "\n________________");
		}
		return true;
	}
	
	public void showMessageInterfaceChoices(MessageController messageControllerObject) {
		System.out.println("Choose an alternative by typing the number corresponding to the alternative's number and then pressing enter:");
		System.out.println("(1) Create a message");
		System.out.println("(2) View all own messages");
		System.out.println("(3) View all messages");
		System.out.println("(4) End program");
		Scanner input = new Scanner(System.in);
		String chosenOption = input.nextLine();
		
		switch(chosenOption) {
			case "1":
				System.out.println("Write the message that you want to create and press enter to post it:");
				String inputtedMessage = input.nextLine();
				this.submitWriteMessage(inputtedMessage, messageControllerObject);
				this.showMessageInterfaceChoices(messageControllerObject);
				break;
			case "2":
				this.showAllOwnMessages(messageControllerObject);
				System.out.println("Would you like to delete a message? (Yes/No)");
				String ans = input.nextLine();
				if (ans.equals("Yes") || ans.equals("yes") || ans.equals("Y") || ans.equals("y")) {
					System.out.println("Type in the id of the message you would like to delete:");
					int inputtedId = input.nextInt();
					if (this.submitDeleteMessage(inputtedId, messageControllerObject)) {
						System.out.println("Message has been successfully deleted!\n");
					} else {
						System.out.println("Couldn't find message to delete... Or maybe you tried to delete someone else's message...\n");
					}
					this.showMessageInterfaceChoices(messageControllerObject);
				} else {
					this.showMessageInterfaceChoices(messageControllerObject);
				}
				break;
			case "3":
				this.showAllMessages();
				this.showMessageInterfaceChoices(messageControllerObject);
				break;
			case "4":
				System.out.println("You have now ended the program. Bye bye ;)");
				break;
			default:
				System.out.println("\nThe option you chose does not exist.\n");
				this.showMessageInterfaceChoices(messageControllerObject);
				break;
		}
		
		input.close();
	}
	
	public boolean submitDeleteMessage(int id, MessageController messageControllerObject) {
		return messageControllerObject.deleteMessage(id);
	}
	
	public boolean submitWriteMessage(String content, MessageController messageControllerObject) {
		if (messageControllerObject.writeMessage(content)) {
			System.out.println("The message " + content + " has been posted by " + messageControllerObject.logged_in_username);
			return true;
		} else {
			System.out.println("Message couldn't be posted.");
		}
		return false;
	}
	
}
