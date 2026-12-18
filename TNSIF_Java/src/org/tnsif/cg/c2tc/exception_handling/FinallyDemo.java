package org.tnsif.cg.c2tc.exception_handling;

public class FinallyDemo {

	public static void main(String[] args) {
		
		try {
			int data = 10/0;
			System.out.println(data);
		}catch(ArithmeticException e) {
			System.out.println(e);
		}
		finally {
			System.out.println("\n****Finally block executed****\n");
		}

	}

}
