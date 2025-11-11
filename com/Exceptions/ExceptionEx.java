package com.Exceptions;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionEx {
public static void main(String args[]) {
	try {
		System.out.println("Connection Established");
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number1: ");
		int num1 = sc.nextInt();
		
		System.out.println("Enter the Number2:");
		int num2 = sc.nextInt();
		
		int result = num1/num2;
		System.out.println(result);
		
		System.out.println("Enter the Size of an Array: ");
		int n = sc.nextInt();
		int[] ar = new int[n];
		
		System.out.println("Enter the Data:");
		int data=sc.nextInt();
		
		System.out.println("Enter the Index to Store Data: ");
		int index=sc.nextInt();
		ar[index]=data;
		
		sc.close();
	} 
	catch(ArithmeticException  e){
		System.out.println("Give Non-Zero Denominator");
	}
	catch(NegativeArraySizeException f) {
		System.out.println("Give Positive Integer for Array Size");
		
	}
	catch(InputMismatchException g) {
		System.out.println("Give Valid Input");
	}
	catch(ArrayIndexOutOfBoundsException  h) {
		System.out.println("Choose Index Between Array Size");
	}
	//we can go with this one default exception also 
	//because this is the parent class of all child class exceptions
	//if we place this top side....we have to remove the child class exception.
	//because it will treat as duplicate exceptions thats why we have to remove.
	catch(Exception i) {
		System.out.println("Invalid Input");
		i.printStackTrace();
	}
	//if we use finally block without catch it will execute the finally block
	//whether it is exception arrived or not
	//even if exception arrived also it shown us only after the finally block executed 
//	finally {
//		System.out.println("Finally Block");
//	}
//	
	System.out.println("Connection Terminated");
	
}
}
