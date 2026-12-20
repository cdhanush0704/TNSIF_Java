package org.tnsif.cg.c2tc.stringdemo;

public class StringBuilderDemo {

	public static void main(String[] args) {
		
		StringBuilder sb = new StringBuilder("Initial Value");
		sb.append(" appended");
		sb.append(" again");
		
		System.out.println(sb);
		
		sb.insert(15, " [insert] ");
		
		System.out.println(sb);
		
		sb.replace(16, 27, " [replaced] ");
		
		System.out.println(sb);
		
		sb.delete(2, 4);
		
		
	}

}
