package org.tnsif.cg.c2tc.exception_handling;

public class NullPointerExceptionDemo {

	private static String s;

	public static void main(String[] args) {
		
		try {
			s = null;
			
			System.out.println(s.length());
		}
		catch(NullPointerException e)
		{
			System.out.println(e);
		}

	}

}
