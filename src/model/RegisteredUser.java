package model;

public class RegisteredUser extends User {
	protected String name;
	protected String username;
	protected String password;
	protected String role;
	
	public RegisteredUser(String name, String username, String password, String role) {
		this.name = name;
		this.username = username;
		this.password = password;
		this.role = role;
	}
	
	protected boolean set_name(String name) {
		this.name = name;
		return true;
	}
	
	protected boolean set_username(String username) {
		this.username = username;
		return true;
	}
	
	protected boolean set_password(String password) {
		this.password = password;
		return true;
	}
	
	protected boolean set_role(String role) {
		this.role = role;
		return true;
	}
	
	protected String get_name() {
		return this.name;
	}
	
	protected String get_username() {
		return this.username;
	}
	
	protected String get_password() {
		return this.password;
	}
	
	protected String get_role() {
		return this.role;
	}
	
	public static boolean login(String username, String password) {
		for (RegisteredUser regUser: registeredUsers) {
			if (regUser.username.equals(username) && regUser.password.equals(password)) {
				return true;
			}
		}
		return false;
	}
	
	public String toString() {
		return "name: " + this.name + ", username: " + this.username + ", password: " + this.password + ", role: " + this.role;
	}
	
	//Hard coded data
	private static RegisteredUser[] registeredUsers = {
	    new RegisteredUser("John Nash", "jnash", "123", "User"),
	    new RegisteredUser("Muhammad Humayoun", "mhuma", "789", "User")
	}; 
}
