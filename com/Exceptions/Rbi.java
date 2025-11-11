package com.Exceptions;

import java.util.Scanner;
class InvalidException extends Exception{
	void getMsg() {
		System.out.println("Invalid Pin Number");
	}
}
class Atm {
	int pinNumber=12345;
	int p;
	public void userInput() {
		System.out.println("Enter Pin Number");
		Scanner scan = new Scanner(System.in);
		p=scan.nextInt();
		//scan.close();
		
	}
	
	public void validate() throws Exception{
		if(pinNumber==p) {
			System.out.println("Collect Your Money");
		}
		else {
			
			InvalidException ipe = new InvalidException();
			ipe.getMsg();
			throw ipe;
		}
	}
}
class Bank {
	public void start()  {
		Atm a = new Atm();
		
		try {
			a.userInput();
			a.validate();
		} 
		catch (Exception e) {
			// TODO Auto-generated catch block
			try {
				a.userInput();
				a.validate();
			}
			catch(Exception f) {
				try {
					a.userInput();
					a.validate();
				}
				catch(Exception g) {
					System.out.println("CARD BLOCKED> CONTACT BANK");
				}
				
			}	
		}
	}
}
public class Rbi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Bank b = new Bank();
		b.start();

	}

}
