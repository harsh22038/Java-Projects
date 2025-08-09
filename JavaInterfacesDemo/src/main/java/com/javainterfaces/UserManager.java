package com.javainterfaces;
import java.util.ArrayList;
import java.util.List;

public class UserManager implements UserOperations {
	private final List<User> userList= new ArrayList<>();
	@Override
	public void addUser(User user) {
		userList.add(user);
		System.out.println("User added successfully...");
	}
	
	@Override
	public void displayUser() {
		if(userList.isEmpty()) {
			System.out.println("No users to display...");
		}
		else
		{
			System.out.println("User List: ");
			for(User user:userList) {
				System.out.println(user);
			}
		}
	}
	
	@Override
	public List<User>getAllUsers(){
		return userList;
		
	}
}
