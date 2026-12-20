package org.tnsif.cg.c2tc.stringdemo;

public class StringMethodsDemo {

	public static void main(String[] args) {
		
		String str = "Hello world";
		
		int l = str.length();
		System.out.println("Length : "+l);
		
		char ch = str.charAt(6);
		System.out.println("Char at index 6 : "+ch);
		
		String s = str.substring(6);
		System.out.println(s);
		
		String s1 = str.substring(2,6);
		System.out.println(s1);
		
		String s3 = str.toLowerCase();
		System.out.println(s3);
		
		String s4 = str.toUpperCase();
		System.out.println(s4);
		
//		String s5 = str.reverse();
//		System.out.println(s3);
		
	}

}
