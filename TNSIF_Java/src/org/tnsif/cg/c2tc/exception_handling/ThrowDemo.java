package org.tnsif.cg.c2tc.exception_handling;

public class ThrowDemo {

	public static void main(String[] args) {
		
		int age = 15;
		
		if(age<18) {
			throw new ArithmeticException("Your not eligible");
		}
		else {
			System.out.println("You are eligible");
		}

	}

}
