package org.tnsif.cg.c2tc.exception_handling;

public class TypesOfErrorsDemo {
	
	public static void main(String[] args) {
		int num1 = 12;
		int num2 = 2;
		
		int sum = add(num1, num2);
		
//		System.out.println("Sum : "+Sum); compile time error
		
		System.out.println("Sum : "+sum);
	}
	
	static int add(int a, int b) {
//		return a-b; //Logical error
		return a+b;
	}

}
