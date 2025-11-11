package com.Exceptions;

import java.util.Scanner;
class UserAgeException extends Exception {
	
}
class User{
	int age;
	void userAge() {
		System.out.println("Enter the Age:");
		Scanner scan = new Scanner(System.in);
		age=scan.nextInt();
		
		
	}
	void validate() throws Exception {
		if(age>=18 && age<65) {
			System.out.println("Collect Your License");
			
		}
		else {
			if(age<18) {
				System.out.println("You are not Eligible You are too Young");
				UserAgeException ae = new UserAgeException();
				throw ae;
			}
			else if(age>65){
				System.out.println("You are not Eligible You are Older");
				UserAgeException ae = new UserAgeException();
				throw ae;
			}
		}
	}
}
class Fault {
	void userFaultAge() {
		User u = new User();
		try {
			u.userAge();
			u.validate();
		}
		catch(Exception e) {
			try {
				u.userAge();
				u.validate();
			}
			catch (Exception f) {
				try {
					u.userAge();
					u.validate();
				}
				catch(Exception g) {
					System.out.println("Your attempts Completed You are Blocked");
				}
			}
		}
		finally {
			System.out.println("Thanks For Attending ");
		}
	}
}
public class License {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Fault t = new Fault();
		t.userFaultAge();
		
		

	}

}
