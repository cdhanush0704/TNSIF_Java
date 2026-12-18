package org.tnsif.cg.c2tc.exception_handling;

public class TryCatchDemo {
	
	public static void main(String[] args) {
		
		int num[] = new int[5];
		
		
		try {
			num[8] = 50/0;
			System.out.println("***Try Block");
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Index out of bounds exception");
		}
		catch(ArithmeticException e) {
			System.out.println("Arithmetic Exception "+e.getMessage());
		}
	}

}
