package org.tnsif.cg.c2tc.collections;

import java.util.LinkedList;

public class LinkedListDemo {
	
	public static void main(String[] args) {
		
		LinkedList<String> history = new LinkedList<String>();
		
		history.add("google.com");
		history.add("youtube.com");
		history.addFirst("Home");
		history.addLast("gmail.com");
		
		System.out.println("List : "+history);
		
		System.out.println("First : "+history.getFirst());
		System.out.println("Last : "+history.getLast());
		
		history.removeFirst();
		history.removeLast();
		System.out.println("After removal :"+history);
		
	}

}
