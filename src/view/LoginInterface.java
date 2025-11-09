package view;
import controller.*;
import java.util.Scanner;

public class LoginInterface {
	public void showLoginInterfaceChoices() {
		System.out.println("Choose an alternative by typing the number corresponding to the alternative's number and then pressing enter:");
		System.out.println("(1) Login as a registered user");
		System.out.println("(2) Enter as a guest");
		Scanner input = new Scanner(System.in);
		String chosenOption = input.nextLine();
		
		
		
		switch(chosenOption) {
			case "1":
				System.out.println("Enter your username:");
				String inputtedUsername = input.nextLine();
				System.out.println("Enter your password:");
				String inputtedPassword = input.nextLine();
				
				if (submitLoginDetails(inputtedUsername, inputtedPassword)) {
					MessageController messageController = new MessageController();
					System.out.println("You've logged in successfully!!!\n");
					messageController.set_logged_in_username(inputtedUsername);
				} else {
					System.out.println("You entered the wrong username/password. \n");
					this.showLoginInterfaceChoices();
				}
				break;
			case "2":
				LoginController loginController = new LoginController();
				loginController.enterAsGuest(this);
				break;
			default:
				System.out.println("The option you chose does not exist. \n");
				this.showLoginInterfaceChoices();
				break;
		}
		
		input.close();
	}
	
	public boolean submitLoginDetails(String username, String password) {
		LoginController loginController = new LoginController();
		return loginController.login(username, password);
	}
}
