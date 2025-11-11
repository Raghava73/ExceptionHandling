package com.Exceptions;

import java.util.Scanner;

class Demoo1{
	
	void alpha() throws Exception  {
		System.out.println("Connection Established2");
		
		try {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter the Number1: ");
			int num1 = sc.nextInt();
			
			System.out.println("Enter the Number2: ");
			int num2 = sc.nextInt();
			
			int result = num1/num2;
			System.out.println(result);
			
			sc.close();
		}
		catch (Exception e) {
			System.out.println("Handled in alpha");
			System.out.println(e);
			e.printStackTrace();
			//System.out.println(e); by printing this it will give description
			throw e;
			//after catching the error we have to rethrow the error
			//above we mention starting it will throws an exception
			//here it is throwing an exception we have to catch it
		}
		//if we use finally block either it throws error it doesnt matter 
		//it will execute the block
		finally {
			System.out.println("Connection Terminated1");
		}	
	}
}

public class SecondEx {
	public static void main(String args[]) {
		System.out.println("Connection Established1");
		Demoo1 d = new Demoo1();
		
		//for catching an exception here we will use try catch blocks
		
		try{
			d.alpha();
		}
		catch(Exception e) {
			System.out.println("Handled in Main Method");
		}
		System.out.println("Connection Terminated2");
	}
	

}
