package controller;
import model.*;
import view.*;
import java.util.*;

public class LoginController {
	
	public boolean login(String username, String password) {
		return RegisteredUser.login(username, password);
	}
	
	public boolean enterAsGuest(LoginInterface loginInterfaceObject) {
		GuestInterface.showAllMessages();
		System.out.println("You've now been shown all messages, which is the only thing you can do as a guest, would you like to go back? (Yes/No)");
		Scanner input = new Scanner(System.in);
		String ans = input.nextLine();
		if (ans.equals("Yes") || ans.equals("yes") || ans.equals("Y") || ans.equals("y")) {
			loginInterfaceObject.showLoginInterfaceChoices();
		} else if (ans.equals("No") || ans.equals("no") || ans.equals("N") || ans.equals("n")) {
			System.out.println("Ok!! BYE BYEEEE");
		} else {
			System.out.println("What does that mean??? *shuts myself down*");
		}
		input.close();
		return true;
	}
	
}
